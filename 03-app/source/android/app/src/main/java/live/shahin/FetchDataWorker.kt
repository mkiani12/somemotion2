package live.shahin

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import live.shahin.data.FetchDataHelper
import live.shahin.data.FetchDataHelper.getStatics
import live.shahin.data.SessionExpiredException
import live.shahin.helper.InternetHelper.isInternetAvailable
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class FetchDataWorker(private val context: Context, params: WorkerParameters) :
    CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        try {
            if (!context.isInternetAvailable()) {
                // Cached data keeps showing (see renderWidget); the next periodic run retries.
                MyWidgetProvider.renderStatusAll(applicationContext, false, R.string.widget_status_offline)
                return Result.success()
            }
            updateWidgets()
            return Result.success()
        } finally {
            // Self-chain: keep refreshing on the ~5-min cadence while at least one widget exists.
            if (MyWidgetProvider.appWidgetIds(applicationContext).isNotEmpty()) {
                MyWidgetProvider.scheduleNextRefresh(applicationContext)
            }
        }
    }

    /** Refreshes every placed widget using its own project, then re-renders it with its own settings. */
    private suspend fun updateWidgets(): Boolean {
        val ids = MyWidgetProvider.appWidgetIds(applicationContext)
        if (ids.isEmpty()) return true

        ids.forEach {
            MyWidgetProvider.renderWidget(applicationContext, it, null, true, R.string.widget_status_updating)
        }

        if (!FetchDataHelper.hasSession()) {
            ids.forEach {
                MyWidgetProvider.renderWidget(applicationContext, it, null, false, R.string.widget_status_signed_out)
            }
            return false
        }

        // Widgets without a chosen project — prompt to configure.
        ids.filter { !WidgetPrefs.hasProject(applicationContext, it) }.forEach {
            MyWidgetProvider.renderWidget(applicationContext, it, null, false, R.string.widget_status_no_sites)
        }

        // Fetch each distinct project once, fan the result out to every widget showing it.
        val byProject = ids
            .filter { WidgetPrefs.hasProject(applicationContext, it) }
            .groupBy { WidgetPrefs.projectId(applicationContext, it) }

        val online = applicationContext.isInternetAvailable()
        val time = SimpleDateFormat("HH:mm", Locale.ENGLISH).format(Date())
        var allOk = true

        for ((projectId, widgetIds) in byProject) {
            val title = WidgetPrefs.projectTitle(applicationContext, widgetIds.first())
            try {
                val data = getStatics(projectId, title, null)
                widgetIds.forEach {
                    MyWidgetProvider.renderWidget(
                        applicationContext, it, data, false, R.string.widget_status_updated, time
                    )
                }
            } catch (_: SessionExpiredException) {
                allOk = false
                widgetIds.forEach {
                    MyWidgetProvider.renderWidget(applicationContext, it, null, false, R.string.widget_status_session_expired)
                }
            } catch (_: Exception) {
                allOk = false
                val res = if (online) R.string.widget_status_error else R.string.widget_status_offline
                widgetIds.forEach {
                    MyWidgetProvider.renderWidget(applicationContext, it, null, false, res)
                }
            }
        }
        return allOk
    }
}

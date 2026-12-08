package live.shahin

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.work.Configuration
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import io.appmetrica.analytics.AppMetrica
import io.appmetrica.analytics.AppMetricaConfig
import java.util.concurrent.TimeUnit

private const val widgetWorkName = "widget_update_work"

class App : Application(), Configuration.Provider {

    override fun onCreate() {
        super.onCreate()
        initAnalytics()
        scheduleWidgetUpdate(this)
//        logger("HASH: " + AppSignatureHelper(this).appSignatures[0])
    }

    private fun scheduleWidgetUpdate(context: Context) {
        val workManager = WorkManager.getInstance(context)

        workManager.getWorkInfosForUniqueWorkLiveData(widgetWorkName)
            .observeForever { workInfos ->
                if (workInfos.isNullOrEmpty()) {
                    val workRequest =
                        PeriodicWorkRequestBuilder<FetchDataWorker>(30, TimeUnit.MINUTES)
                            .setConstraints(
                                Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED)
                                    .build()
                            )
                            .build()

                    workManager.enqueueUniquePeriodicWork(
                        widgetWorkName,
                        ExistingPeriodicWorkPolicy.KEEP,
                        workRequest
                    )
                }
            }
    }

    override val workManagerConfiguration
        get() = Configuration.Builder()
            .setMinimumLoggingLevel(Log.DEBUG)
            .build()

    private fun initAnalytics() {
        if (!MODE_DEBUG) {
            val config = AppMetricaConfig.newConfigBuilder(APP_METRICA_API_KEY).build()
            AppMetrica.activate(this, config)
        }
    }
}




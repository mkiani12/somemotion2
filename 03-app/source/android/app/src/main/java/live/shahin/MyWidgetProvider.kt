package live.shahin

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.util.Log
import android.view.View
import android.widget.RemoteViews
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import live.shahin.activity.MainActivity
import live.shahin.activity.WidgetSettingActivity
import live.shahin.data.WidgetData
import live.shahin.helper.CalculateHelper.localizeDigits
import live.shahin.helper.DateAndTimeHelper
import java.util.Locale
import java.util.concurrent.TimeUnit

private const val ACTION_UPDATE = "update_shahin"

// PendingIntent request-code bases keep the three per-widget intents distinct per id.
private const val PI_MAIN = 1_000_000
private const val PI_REFRESH = 2_000_000
private const val PI_CONFIG = 3_000_000

// Refresh cadence. updatePeriodMillis can't go below 30 min and PeriodicWorkRequest below 15,
// so the 5-min cadence is driven by a self-chained OneTimeWork (see scheduleNextRefresh).
private const val WIDGET_REFRESH_MINUTES = 5L
private const val WORK_NOW = "widget_refresh_now"
private const val WORK_PERIODIC = "widget_refresh_periodic"

class MyWidgetProvider : AppWidgetProvider() {

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_UPDATE) {
            fetchAndUpdateWidget(context)
        }
    }

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        super.onUpdate(context, appWidgetManager, appWidgetIds)
        // Paint the last cached data immediately (reboot, app update, periodic tick, resize)
        // so the widget never flashes the empty initial layout, then refresh in the background.
        renderCachedAll(context)
        fetchAndUpdateWidget(context)
    }

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        // First widget placed — load now; the worker then arms the periodic refresh loop.
        fetchAndUpdateWidget(context)
    }

    override fun onDisabled(context: Context) {
        super.onDisabled(context)
        // Last widget removed — stop the refresh loop.
        cancelRefreshes(context)
    }

    override fun onDeleted(context: Context, appWidgetIds: IntArray) {
        super.onDeleted(context, appWidgetIds)
        appWidgetIds.forEach { WidgetPrefs.delete(context, it) }
    }

    companion object {

        fun appWidgetIds(context: Context): IntArray =
            AppWidgetManager.getInstance(context)
                .getAppWidgetIds(ComponentName(context, MyWidgetProvider::class.java))

        /** Render a status (no data) to every placed widget — e.g. "Updating…". */
        fun renderStatusAll(context: Context, isLoading: Boolean, statusResId: Int) {
            appWidgetIds(context).forEach { renderWidget(context, it, null, isLoading, statusResId) }
        }

        /** Instantly repaint every widget that has cached data (used on system redraws/reboot). */
        fun renderCachedAll(context: Context) {
            appWidgetIds(context).forEach { id ->
                if (WidgetPrefs.loadData(context, id) != null) {
                    renderWidget(context, id, null, false, R.string.widget_status_updated)
                }
            }
        }

        /**
         * Render ONE widget instance using its own per-widget settings: theme (layout),
         * language (localized status + day names), and background transparency.
         */
        fun renderWidget(
            context: Context,
            appWidgetId: Int,
            data: WidgetData?,
            isLoading: Boolean,
            statusResId: Int,
            statusArg: String? = null
        ) {
            val isLight = resolveIsLight(context, WidgetPrefs.themeSetting(context, appWidgetId))
            val locale = Locale(WidgetPrefs.resolvedLang(context, appWidgetId))
            val localized = localizedContext(context, locale)

            // Fresh data wins; otherwise fall back to the last cached data so loading/redraw/
            // failure states keep showing the chart instead of going blank. Cache fresh data.
            if (data != null) WidgetPrefs.saveData(context, appWidgetId, data, statusArg)
            val effective = data ?: WidgetPrefs.loadData(context, appWidgetId)

            val views = RemoteViews(
                context.packageName,
                if (isLight) R.layout.widget_layout_light else R.layout.widget_layout_dark
            )

            applyBackgroundAlpha(views, WidgetPrefs.alpha(context, appWidgetId))

            views.setOnClickPendingIntent(R.id.main, mainPendingIntent(context, appWidgetId))
            views.setOnClickPendingIntent(R.id.setting_button, configPendingIntent(context, appWidgetId))
            views.setOnClickPendingIntent(R.id.refresh_button, refreshPendingIntent(context, appWidgetId))

            views.setViewVisibility(R.id.pb, if (isLoading) View.VISIBLE else View.INVISIBLE)
            views.setViewVisibility(R.id.refresh_button, if (isLoading) View.INVISIBLE else View.VISIBLE)
            views.setViewVisibility(
                R.id.ll_bottom,
                if (effective != null) View.VISIBLE else View.INVISIBLE
            )

            views.setTextViewText(
                R.id.updated_time,
                statusText(localized, context, appWidgetId, data, effective, isLoading, statusResId, statusArg)
                    .toString().localizeDigits(locale)
            )

            // Static body labels must follow the per-widget locale, not the system one.
            views.setTextViewText(R.id.textView2, localized.getString(R.string.widget_realtime))
            views.setTextViewText(R.id.textView3, localized.getString(R.string.widget_yesterday))
            views.setTextViewText(R.id.textView4, localized.getString(R.string.widget_today))

            if (effective != null) {
                views.setTextViewText(R.id.website, effective.website)
                views.setTextViewText(R.id.count_relatime, effective.active.localizeDigits(locale))
                views.setTextViewText(R.id.count_yesterday, effective.yesterday.localizeDigits(locale))
                views.setTextViewText(R.id.count_today, effective.today.localizeDigits(locale))
                views.setTextViewText(R.id.growth_percent, "${effective.percent}%".localizeDigits(locale))

                if (effective.isGrow) {
                    views.setInt(R.id.perce, "setBackgroundResource", R.drawable.curv_green)
                    views.setImageViewResource(R.id.iv_growth, R.drawable.ic_trend_up)
                } else {
                    views.setInt(R.id.perce, "setBackgroundResource", R.drawable.curv_red)
                    views.setImageViewResource(R.id.iv_growth, R.drawable.ic_trend_down)
                }

                val dayIds = intArrayOf(
                    R.id.day_name_0, R.id.day_name_1, R.id.day_name_2, R.id.day_name_3,
                    R.id.day_name_4, R.id.day_name_5, R.id.day_name_6
                )
                val countIds = intArrayOf(
                    R.id.count_0, R.id.count_1, R.id.count_2, R.id.count_3,
                    R.id.count_4, R.id.count_5, R.id.count_6
                )
                val barIds = arrayOf(
                    intArrayOf(R.id.bar_0_0, R.id.bar_0_1, R.id.bar_0_2, R.id.bar_0_3, R.id.bar_0_4),
                    intArrayOf(R.id.bar_1_0, R.id.bar_1_1, R.id.bar_1_2, R.id.bar_1_3, R.id.bar_1_4),
                    intArrayOf(R.id.bar_2_0, R.id.bar_2_1, R.id.bar_2_2, R.id.bar_2_3, R.id.bar_2_4),
                    intArrayOf(R.id.bar_3_0, R.id.bar_3_1, R.id.bar_3_2, R.id.bar_3_3, R.id.bar_3_4),
                    intArrayOf(R.id.bar_4_0, R.id.bar_4_1, R.id.bar_4_2, R.id.bar_4_3, R.id.bar_4_4),
                    intArrayOf(R.id.bar_5_0, R.id.bar_5_1, R.id.bar_5_2, R.id.bar_5_3, R.id.bar_5_4),
                    intArrayOf(R.id.bar_6_0, R.id.bar_6_1, R.id.bar_6_2, R.id.bar_6_3, R.id.bar_6_4),
                )

                for (i in 0..6) {
                    val day = effective.daily.getOrNull(i)
                    views.setTextViewText(
                        dayIds[i],
                        if (day != null) DateAndTimeHelper.getShortDayName(day.date, locale) else ""
                    )
                    views.setTextViewText(countIds[i], (day?.count ?: "").localizeDigits(locale))
                    val level = day?.barLevel ?: -1
                    for (j in 0..4) {
                        views.setViewVisibility(barIds[i][j], if (j == level) View.VISIBLE else View.GONE)
                    }
                }
            }

            AppWidgetManager.getInstance(context).updateAppWidget(appWidgetId, views)
        }

        /** Refresh now (manual button / app open / onUpdate). The worker re-arms the loop. */
        fun fetchAndUpdateWidget(context: Context) {
            WorkManager.getInstance(context).enqueueUniqueWork(
                WORK_NOW,
                ExistingWorkPolicy.KEEP,
                OneTimeWorkRequestBuilder<FetchDataWorker>().build()
            )
        }

        /**
         * (Re)arm the next refresh ~[WIDGET_REFRESH_MINUTES] minutes out. The worker calls this
         * at the end of every run, so the widget keeps refreshing on a 5-min cadence while at
         * least one is placed. WorkManager persists the pending job across reboots and defers it
         * under Doze/battery-saver — ~5 min while the device is active, longer while it's saving
         * power (the correct, battery-friendly behavior).
         */
        fun scheduleNextRefresh(context: Context) {
            val request = OneTimeWorkRequestBuilder<FetchDataWorker>()
                .setInitialDelay(WIDGET_REFRESH_MINUTES, TimeUnit.MINUTES)
                .build()
            WorkManager.getInstance(context).enqueueUniqueWork(
                WORK_PERIODIC,
                ExistingWorkPolicy.REPLACE,
                request
            )
        }

        /** Stop all scheduled refreshes (last widget removed). */
        fun cancelRefreshes(context: Context) {
            WorkManager.getInstance(context).apply {
                cancelUniqueWork(WORK_NOW)
                cancelUniqueWork(WORK_PERIODIC)
            }
        }

        // ---- helpers ----------------------------------------------------------

        /**
         * The status line, cache-aware:
         * - fresh data → "Updated at <time>";
         * - refreshing over a cached chart → "Updating…";
         * - actionable states (sign-in / session-expired / no-project) surface even with a
         *   cached chart so the user knows to act;
         * - any other failure or instant redraw with cached data → keep the last "Updated at
         *   <time>" so the widget stays stable instead of nagging;
         * - no cached data (genuine first load) → the raw status.
         */
        private fun statusText(
            localized: Context,
            context: Context,
            appWidgetId: Int,
            data: WidgetData?,
            effective: WidgetData?,
            isLoading: Boolean,
            statusResId: Int,
            statusArg: String?
        ): CharSequence {
            if (data == null && effective != null && isLoading) {
                return localized.getString(R.string.widget_status_updating)
            }
            val actionable = statusResId == R.string.widget_status_signed_out ||
                statusResId == R.string.widget_status_session_expired ||
                statusResId == R.string.widget_status_no_sites
            if (data == null && effective != null && !actionable) {
                WidgetPrefs.updatedAt(context, appWidgetId)?.let {
                    return localized.getString(R.string.widget_status_updated, it)
                }
            }
            return if (statusArg != null) localized.getString(statusResId, statusArg)
            else localized.getString(statusResId)
        }

        private fun resolveIsLight(context: Context, themeSetting: String): Boolean = when (themeSetting) {
            THEME_LIGHT -> true
            THEME_DARK -> false
            else -> (context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                Configuration.UI_MODE_NIGHT_NO
        }

        private fun localizedContext(context: Context, locale: Locale): Context {
            val config = Configuration(context.resources.configuration)
            config.setLocale(locale)
            return context.createConfigurationContext(config)
        }

        private fun applyBackgroundAlpha(views: RemoteViews, alphaPercent: Int) {
            // The rounded background is a full-size ImageView (widget_bg); driving its
            // image alpha keeps the 25dp corners at every opacity on every API level
            // (unlike setBackgroundColor, which flattens the drawable to square corners).
            val a = (alphaPercent.coerceIn(0, 100) * 255) / 100
            views.setInt(R.id.widget_bg, "setImageAlpha", a)
        }

        private fun mainPendingIntent(context: Context, id: Int): PendingIntent =
            PendingIntent.getActivity(
                context, PI_MAIN + id,
                Intent(context, MainActivity::class.java),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

        private fun refreshPendingIntent(context: Context, id: Int): PendingIntent =
            PendingIntent.getBroadcast(
                context, PI_REFRESH + id,
                Intent(context, MyWidgetProvider::class.java).setAction(ACTION_UPDATE),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

        private fun configPendingIntent(context: Context, id: Int): PendingIntent =
            PendingIntent.getActivity(
                context, PI_CONFIG + id,
                Intent(context, WidgetSettingActivity::class.java)
                    .setAction(AppWidgetManager.ACTION_APPWIDGET_CONFIGURE)
                    .putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, id),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
    }
}

fun logger(log: Any?) {
    Log.d("shahin_debug", log.toString())
}

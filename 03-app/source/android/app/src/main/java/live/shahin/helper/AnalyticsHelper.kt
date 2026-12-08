package live.shahin.helper

import io.appmetrica.analytics.AppMetrica
import live.shahin.MODE_DEBUG

object AnalyticsHelper {
    fun trackEvent(key: String, value: Map<String, String>) {
        if (!MODE_DEBUG)
            AppMetrica.reportEvent(key, value)
    }
}
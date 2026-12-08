package live.shahin.data

import android.graphics.Bitmap
import android.webkit.CookieManager
import live.shahin.BuildConfig
import live.shahin.data.RetrofitClient.apiService
import live.shahin.helper.CalculateHelper
import live.shahin.helper.CalculateHelper.formatNumber
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import retrofit2.HttpException

/** Thrown when the WebView session can't authenticate the API even after a refresh. */
class SessionExpiredException : Exception()

object FetchDataHelper {

    /**
     * True when the in-app WebView holds a live site session we can reuse. The widget
     * never logs in itself — it piggybacks on the cookies the logged-in WebView stores.
     *
     * core-api (the API behind my.shahin.live since the 2026-11-17 cutover) names the auth
     * cookies `asm_at` / `asm_rt` (ASM_AUTH_ACCESS_COOKIE / ASM_AUTH_REFRESH_COOKIE) and
     * sets them at `path=/`, so a root lookup sees them. The legacy names are kept as a
     * fallback for older deployments; checking for "any cookie" would false-positive on
     * the login page, which already sets theme/i18n cookies.
     */
    fun hasSession(): Boolean {
        val cookies = CookieManager.getInstance().getCookie(BuildConfig.PWA_URL) ?: return false
        return SESSION_COOKIE_NAMES.any { cookies.contains(it) }
    }

    /** cookie names that prove a session: core-api v2 first, the retired v1 pair after. */
    private val SESSION_COOKIE_NAMES = listOf("asm_at=", "asm_rt=", "AuthToken=", "AuthRefreshToken=")

    suspend fun getWebsites(): List<WebsiteModel>? {
        val docs = runWithAuthRetry { apiService.getWebsites().data?.projectList?.docs }
        return docs?.filter { it.id != null && !it.title.isNullOrEmpty() }
    }

    suspend fun getStatics(
        projectId: String,
        websiteUrl: String,
        icon: Bitmap?
    ): WidgetData {
        val stats = runWithAuthRetry {
            apiService.getStats(WidgetStatsRequest(variables = WidgetStatsVariables(projectId))).data
        } ?: throw SessionExpiredException()

        // v2 gap-fills every bucket of the window and keeps each series index-aligned to
        // `buckets`, so zipping them by position is safe; the widget shows the last 7 days.
        val buckets = stats.historical?.buckets.orEmpty()
        val values = stats.historical?.series?.firstOrNull()?.values.orEmpty()
        val points = buckets.mapIndexed { index, bucket ->
            (bucket.key ?: "") to (values.getOrNull(index)?.pageViews ?: 0L).toInt()
        }.takeLast(7)

        val dates = points.map { it.first }
        val pageViews = points.map { it.second }

        val barLevels = CalculateHelper.mapToRange0to4(pageViews)
        val dailyStats = dates.mapIndexed { index, date ->
            DailyStatics(
                date = date,
                count = pageViews.getOrElse(index) { 0 }.formatNumber(),
                barLevel = barLevels.getOrElse(index) { 0 }
            )
        }

        val todayCount = stats.today?.measures?.pageViews?.toInt() ?: 0
        val yesterdayCount = stats.yesterday?.measures?.pageViews?.toInt() ?: 0
        val active = (stats.realtime?.measures?.pageViews?.toInt() ?: 0).formatNumber()
        val yesterday = yesterdayCount.formatNumber()
        val today = todayCount.formatNumber()

        val percent = CalculateHelper.calculatePercent(todayCount, yesterdayCount)
        val isGrow = percent.toFloatOrNull()?.let { it > 0 } ?: true

        return WidgetData(
            website = websiteUrl,
            daily = dailyStats,
            active = active,
            yesterday = yesterday,
            today = today,
            percent = percent,
            isGrow = isGrow,
            icon = icon
        )
    }

    /** Serializes token refresh so concurrent callers can't rotate the refresh token twice. */
    private val refreshMutex = Mutex()

    /**
     * Runs [block]; if it 401s or comes back empty (unauthenticated 200), refreshes the
     * session once and retries. Returns null if it still can't authenticate.
     * Non-auth HTTP/IO errors propagate so the caller can show the right message.
     *
     * The refresh is guarded by [refreshMutex]: when several callers (multiple widgets, the
     * config screen) hit 401 at once, only one actually refreshes. A caller that waited for
     * the lock re-tries the request first — the lock holder may already have rotated the
     * tokens — and only refreshes again if it's still unauthenticated. This avoids overlapping
     * refresh requests that would invalidate each other's refresh token and log the user out.
     */
    private suspend fun <T> runWithAuthRetry(block: suspend () -> T?): T? {
        attempt(block)?.let { return it }

        val refreshed = refreshMutex.withLock {
            // Another caller may have refreshed while we waited for the lock.
            attempt(block)?.let { return it }
            refreshSession()
        }
        if (!refreshed) return null
        return attempt(block)
    }

    /** One call: the result on success, null if unauthenticated (401 / empty); other errors propagate. */
    private suspend fun <T> attempt(block: suspend () -> T?): T? =
        try {
            block()
        } catch (e: HttpException) {
            if (e.code() == 401) null else throw e
        }

    /**
     * POSTs the refresh endpoint (the refresh cookie is attached by the interceptor) and
     * writes the returned Set-Cookie values back into the WebView cookie store so the next
     * request — and the WebView itself — use the rotated tokens.
     */
    private suspend fun refreshSession(): Boolean {
        return try {
            val response = apiService.refreshToken()
            if (!response.isSuccessful) return false
            val cookieManager = CookieManager.getInstance()
            response.headers().values("Set-Cookie").forEach { setCookie ->
                cookieManager.setCookie(BuildConfig.PWA_URL, setCookie)
            }
            cookieManager.flush()
            true
        } catch (_: Exception) {
            false
        }
    }
}

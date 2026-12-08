package live.shahin.helper

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

object DateAndTimeHelper {

    private const val ISO_PATTERN = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"
    private const val DAY_PATTERN = "yyyy-MM-dd"
    private val utcTimeZone = TimeZone.getTimeZone("UTC")
    private val isoFormatter: SimpleDateFormat
        get() = SimpleDateFormat(ISO_PATTERN, Locale.ENGLISH).apply {
            timeZone = utcTimeZone
        }

    private fun getZeroedCalendar(offsetDays: Int = 0): Calendar =
        Calendar.getInstance().apply {
            add(Calendar.DATE, offsetDays)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }

    private fun formatUtc(calendar: Calendar): String = isoFormatter.format(calendar.time)

    private fun formatUtc(date: Date): String = isoFormatter.format(date)

    fun getCurrentTimestamp(): String = formatUtc(Date())

    fun getMidnightTimestamp(): String = formatUtc(getZeroedCalendar())

    fun getPreviousMidnightTimestamp(): String = formatUtc(getZeroedCalendar(-1))

    fun get7DaysAgoTimestamp(): String = formatUtc(getZeroedCalendar(-7))

    fun getSameTimeYesterday(): String =
        Calendar.getInstance().apply { add(Calendar.DATE, -1) }.let(::formatUtc)

    fun getFiveMinutesAgoTimestamp(): String =
        Calendar.getInstance().apply { add(Calendar.MINUTE, -5) }.let(::formatUtc)

    /**
     * The zone the API buckets days in. The widget renders day names from the API's
     * bucket keys, so the request's `context.timeZone` and the labels must agree.
     */
    fun getTimeZoneId(): String = TimeZone.getDefault().id.ifBlank { utcTimeZone.id }

    /**
     * Two-letter weekday for one bar of the widget. Accepts both shapes the API can hand
     * back: a plain day key (`2026-12-03`, which core-api returns for
     * `calendar: GREGORIAN`) and a full ISO instant (the legacy shape). A day key is
     * formatted in UTC — parsed as UTC midnight and formatted in a western zone it would
     * slide to the previous weekday.
     */
    fun getShortDayName(date: String, locale: Locale = Locale.US): String {
        val dayOnly = parseDayKey(date)
        val instant = dayOnly ?: runCatching {
            SimpleDateFormat(ISO_PATTERN, Locale.US).apply { timeZone = utcTimeZone }.parse(date)
        }.getOrNull() ?: return ""

        val zone = if (dayOnly != null) utcTimeZone else TimeZone.getDefault()
        return SimpleDateFormat("EEE", locale).apply { timeZone = zone }.format(instant).take(2)
    }

    private fun parseDayKey(date: String): Date? =
        if (date.length == DAY_PATTERN.length) {
            runCatching {
                SimpleDateFormat(DAY_PATTERN, Locale.US).apply { timeZone = utcTimeZone }.parse(date)
            }.getOrNull()
        } else {
            null
        }
}
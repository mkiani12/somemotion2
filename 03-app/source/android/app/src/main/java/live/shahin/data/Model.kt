package live.shahin.data

import android.graphics.Bitmap
import live.shahin.helper.DateAndTimeHelper

// ---- Websites / projects list ------------------------------------------------
// core-api v2 (ADR-0050 keyset list): `projectList(input: ProjectListInput!)`.
// The input's `limit` is required, max 100.

const val PROJECT_LIST_LIMIT = 100

const val GET_PROJECTS_QUERY =
    "query (\$input: ProjectListInput!) { projectList(input: \$input) { docs { id title } } }"

data class ProjectsResponse(val `data`: ProjectsData?)
data class ProjectsData(val projectList: ProjectList?)
data class ProjectList(val docs: List<WebsiteModel>?)
data class WebsiteModel(val id: String?, val title: String?)

data class GetProjectsRequest(
    val query: String = GET_PROJECTS_QUERY,
    val variables: Map<String, Any?> = mapOf("input" to mapOf("limit" to PROJECT_LIST_LIMIT))
)

// ---- Widget stats ------------------------------------------------------------
// core-api v2: `analyticsTraffic` for the point-in-time counters and `analyticsSeries`
// with DAY buckets for the seven bars, batched into one request through aliases.
//
// `context` pins the day boundaries to the device zone while `calendar: GREGORIAN`
// keeps the bucket keys plain ISO days (`2026-12-03`), which is what
// DateAndTimeHelper.getShortDayName() turns into a weekday in the widget's locale.
// Counts are `BigInt`; graphql-scalars serializes them as plain JSON numbers.

const val WIDGET_STATS_QUERY =
    "query (\$projectId: ID!, \$histFrom: DateTime!, \$histTo: DateTime!, " +
        "\$todayFrom: DateTime!, \$todayTo: DateTime!, \$yFrom: DateTime!, \$yTo: DateTime!, " +
        "\$rtFrom: DateTime!, \$rtTo: DateTime!, \$context: RequestContextInput!) { " +
        "historical: analyticsSeries(input: { projectId: \$projectId, range: { from: \$histFrom, to: \$histTo }, granularity: DAY, context: \$context }) { " +
        "buckets { key } series { values { pageViews } } } " +
        "today: analyticsTraffic(input: { projectId: \$projectId, range: { from: \$todayFrom, to: \$todayTo }, context: \$context }) { measures { pageViews } } " +
        "yesterday: analyticsTraffic(input: { projectId: \$projectId, range: { from: \$yFrom, to: \$yTo }, context: \$context }) { measures { pageViews } } " +
        "realtime: analyticsTraffic(input: { projectId: \$projectId, range: { from: \$rtFrom, to: \$rtTo }, context: \$context }) { measures { pageViews } } }"

data class WidgetStatsRequest(
    val variables: WidgetStatsVariables,
    val query: String = WIDGET_STATS_QUERY
)

/** The reader context core-api buckets in; Gregorian keeps the day keys machine-readable. */
data class RequestContext(
    val timeZone: String = DateAndTimeHelper.getTimeZoneId(),
    val calendar: String = "GREGORIAN",
    val locale: String = "en-US"
)

data class WidgetStatsVariables(
    val projectId: String,
    val histFrom: String = DateAndTimeHelper.get7DaysAgoTimestamp(),
    val histTo: String = DateAndTimeHelper.getCurrentTimestamp(),
    val todayFrom: String = DateAndTimeHelper.getMidnightTimestamp(),
    val todayTo: String = DateAndTimeHelper.getCurrentTimestamp(),
    val yFrom: String = DateAndTimeHelper.getPreviousMidnightTimestamp(),
    val yTo: String = DateAndTimeHelper.getMidnightTimestamp(),
    val rtFrom: String = DateAndTimeHelper.getFiveMinutesAgoTimestamp(),
    val rtTo: String = DateAndTimeHelper.getCurrentTimestamp(),
    val context: RequestContext = RequestContext()
)

data class WidgetStatsResponse(val `data`: WidgetStatsData?)
data class WidgetStatsData(
    val historical: SeriesReport?,
    val today: TrafficReport?,
    val yesterday: TrafficReport?,
    val realtime: TrafficReport?
)
data class SeriesReport(val buckets: List<SeriesBucket>?, val series: List<KeySeries>?)
data class SeriesBucket(val key: String?)
data class KeySeries(val values: List<Measures>?)
data class TrafficReport(val measures: Measures?)
data class Measures(val pageViews: Long?)

// ---- Widget view model -------------------------------------------------------

data class WidgetData(
    val website: String? = "",
    val daily: List<DailyStatics> = listOf(),
    val active: String? = "",
    val yesterday: String? = "",
    val today: String? = "",
    val percent: String? = "",
    val isGrow: Boolean = false,
    // Excluded from JSON caching (Bitmap isn't Gson-friendly; unused since the avatar was removed).
    @field:Transient val icon: Bitmap? = null
)

// `date` is the raw ISO day; the widget formats the day name per its own locale at render time.
data class DailyStatics(val date: String, val count: String, val barLevel: Int)

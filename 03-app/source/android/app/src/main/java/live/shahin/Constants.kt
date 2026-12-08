package live.shahin

const val MODE_DEBUG = false

const val APP_METRICA_API_KEY = "YOUR_APPMETRICA_API_KEY"


const val PREF_KEY_PROJECT_TITLE = "PROJECT_TITLE_v2"
const val PREF_KEY_PROJECT_ID = "PROJECT_ID_v2"
const val PREF_KEY_APP_THEME = "APP_THEME"
const val PREF_KEY_BASE = "SHAHIN_PREF"
const val PREF_KEY_LANG = "LANG"
const val PREF_KEY_FIRST_OPEN = "FIRST_OPEN"

// Per-widget setting values (stored keyed by appWidgetId — see WidgetPrefs)
const val THEME_SYSTEM = "system"
const val THEME_LIGHT = "light"
const val THEME_DARK = "dark"
const val LANG_SYSTEM = "system"
const val WIDGET_ALPHA_DEFAULT = 100


const val requestReportQuery =
    "query (\n \$startDate: DateTime!\n \$endDate: DateTime!\n \$types: [ReportTypes]\n \$projectId: String!\n ) {\n GetGenericReport(\n data: {\n startDate: \$startDate\n endDate: \$endDate\n types: \$types\n projectId: \$projectId\n }\n ) {\npageView\n }\n }"


const val requestDailyReportQuery =
    "query(\n\$startDate: DateTime!\n\$endDate: DateTime!\n\$types: [ReportTypes]!\n\$projectId: String!\n) {\nGetHistogramReport(\n\ndata: {\nstartDate: \$startDate\nendDate:\$endDate\ntypes: \$types\nprojectId: \$projectId\n }\n ) {\ndata {\ndate\npageView\n}\n\nmetaData {\nstartDate\nendDate\nresolution\n}\n}\n}\n"
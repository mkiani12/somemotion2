package live.shahin

import android.content.Context
import com.google.gson.Gson
import live.shahin.data.WidgetData
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Per-appWidgetId widget settings (project, theme, language, background alpha) plus a cache of
 * the last successfully-loaded [WidgetData] so the widget keeps showing its data across redraws,
 * reboots and failed refreshes instead of going blank.
 * Each placed widget is configured independently via [live.shahin.activity.WidgetSettingActivity].
 */
object WidgetPrefs {
    private const val PROJECT_ID = "widget_project_id_"
    private const val PROJECT_TITLE = "widget_project_title_"
    private const val THEME = "widget_theme_"
    private const val LANG = "widget_lang_"
    private const val ALPHA = "widget_alpha_"
    private const val DATA = "widget_data_"
    private const val UPDATED = "widget_updated_"

    private val gson = Gson()

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREF_KEY_BASE, Context.MODE_PRIVATE)

    fun save(
        context: Context,
        id: Int,
        projectId: String,
        projectTitle: String,
        theme: String,
        lang: String,
        alpha: Int
    ) {
        prefs(context).edit().apply {
            putString(PROJECT_ID + id, projectId)
            putString(PROJECT_TITLE + id, projectTitle)
            putString(THEME + id, theme)
            putString(LANG + id, lang)
            putInt(ALPHA + id, alpha)
            apply()
        }
    }

    fun projectId(context: Context, id: Int): String =
        prefs(context).getString(PROJECT_ID + id, "") ?: ""

    fun projectTitle(context: Context, id: Int): String =
        prefs(context).getString(PROJECT_TITLE + id, "") ?: ""

    fun hasProject(context: Context, id: Int): Boolean = projectId(context, id).isNotEmpty()

    /** Stored theme choice (system/light/dark) — for pre-selecting the config UI. */
    fun themeSetting(context: Context, id: Int): String =
        prefs(context).getString(THEME + id, THEME_SYSTEM) ?: THEME_SYSTEM

    /** Stored language choice (system/fa/en) — for pre-selecting the config UI. */
    fun langSetting(context: Context, id: Int): String =
        prefs(context).getString(LANG + id, LANG_SYSTEM) ?: LANG_SYSTEM

    /** Effective language: resolves "system" to the app-wide language. */
    fun resolvedLang(context: Context, id: Int): String {
        val choice = langSetting(context, id)
        if (choice != LANG_SYSTEM) return choice
        return prefs(context).getString(PREF_KEY_LANG, "en") ?: "en"
    }

    fun alpha(context: Context, id: Int): Int =
        prefs(context).getInt(ALPHA + id, WIDGET_ALPHA_DEFAULT)

    // ---- last-loaded data cache ---------------------------------------------

    /** Cache this widget's freshly-loaded data + the "HH:mm" it was loaded at. */
    fun saveData(context: Context, id: Int, data: WidgetData, updatedAt: String?) {
        val time = updatedAt ?: SimpleDateFormat("HH:mm", Locale.ENGLISH).format(Date())
        prefs(context).edit().apply {
            putString(DATA + id, gson.toJson(data))
            putString(UPDATED + id, time)
            apply()
        }
    }

    /** The last cached data for this widget, or null if none/unparseable. */
    fun loadData(context: Context, id: Int): WidgetData? {
        val json = prefs(context).getString(DATA + id, null) ?: return null
        return try {
            gson.fromJson(json, WidgetData::class.java)
        } catch (_: Exception) {
            null
        }
    }

    /** The "HH:mm" the cached data was last loaded at. */
    fun updatedAt(context: Context, id: Int): String? =
        prefs(context).getString(UPDATED + id, null)

    fun delete(context: Context, id: Int) {
        prefs(context).edit().apply {
            remove(PROJECT_ID + id)
            remove(PROJECT_TITLE + id)
            remove(THEME + id)
            remove(LANG + id)
            remove(ALPHA + id)
            remove(DATA + id)
            remove(UPDATED + id)
            apply()
        }
    }
}

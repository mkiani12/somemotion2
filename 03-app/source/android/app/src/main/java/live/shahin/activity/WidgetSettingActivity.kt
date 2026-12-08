package live.shahin.activity

import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import androidx.appcompat.widget.Toolbar
import android.view.View
import android.widget.ArrayAdapter
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.databinding.DataBindingUtil
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import live.shahin.LANG_SYSTEM
import live.shahin.MyWidgetProvider
import live.shahin.PREF_KEY_APP_THEME
import live.shahin.PREF_KEY_LANG
import live.shahin.R
import live.shahin.THEME_DARK
import live.shahin.THEME_LIGHT
import live.shahin.THEME_SYSTEM
import live.shahin.WIDGET_ALPHA_DEFAULT
import live.shahin.WidgetPrefs
import live.shahin.data.FetchDataHelper
import live.shahin.helper.CalculateHelper.localizeDigits
import live.shahin.data.WebsiteModel
import live.shahin.databinding.ActivityWidgetBinding
import java.util.Locale

// The preview renders the widget at its natural home-screen size, then scales to fit
// the available width, so it stays an undistorted miniature instead of a stretched one.
private const val WIDGET_PREVIEW_WIDTH_DP = 330f
private const val WIDGET_PREVIEW_HEIGHT_DP = 180f

/**
 * App-widget configuration screen, styled like One UI grouped settings with a live
 * widget preview on top. Used as the widget's `android:configure` activity (on add and
 * on touch-and-hold reconfigure) and also openable from inside the app.
 * Each placed widget stores its own project / theme / language / background opacity.
 */
class WidgetSettingActivity : BaseActivity() {
    private lateinit var binding: ActivityWidgetBinding
    private var sites: List<WebsiteModel>? = null
    private var selectedPosition = 0
    private var appWidgetId = AppWidgetManager.INVALID_APPWIDGET_ID

    /** The single widget this screen edits (resolved from the launch id or a picker). */
    private var editWidgetId = AppWidgetManager.INVALID_APPWIDGET_ID

    /** The currently inflated preview widget, kept so opacity tweaks don't re-inflate. */
    private var previewRoot: View? = null

    private val langValues = arrayOf(LANG_SYSTEM, "fa", "en")
    private var selectedLangValue = LANG_SYSTEM

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_widget)

        appWidgetId = intent?.extras?.getInt(
            AppWidgetManager.EXTRA_APPWIDGET_ID,
            AppWidgetManager.INVALID_APPWIDGET_ID
        ) ?: AppWidgetManager.INVALID_APPWIDGET_ID
        // Standard config-on-add contract: stay cancelled until the user explicitly saves.
        setResult(
            RESULT_CANCELED,
            Intent().putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
        )

        bindStatusBarSpacer(binding.statusBarBackground)

        // Toolbar icon sides are assigned physically against the force-LTR toolbar (see
        // layout comment): back sits at the visual start (fa: right), save at the visual
        // end (fa: left) — a straight mirror of the en layout. Relative START/END inside
        // an RTL Toolbar is unreliable (both icons piled on one side).
        val rtl = resources.configuration.layoutDirection == View.LAYOUT_DIRECTION_RTL
        setToolbarGravity(binding.ivBack, if (rtl) Gravity.RIGHT else Gravity.LEFT)
        setToolbarGravity(binding.ivSave, if (rtl) Gravity.LEFT else Gravity.RIGHT)
        // ic_back points right; rotate 180° to point left in LTR, leave upright in fa/RTL.
        binding.ivBack.rotation = if (rtl) 0f else 180f

        // The preview must match the REAL widget, which is rendered LTR by the (LTR) launcher
        // host regardless of the widget's own language. Keep both the container and the
        // previewed widget LTR so the fa preview looks exactly like the placed fa widget.
        binding.previewContainer.layoutDirection = View.LAYOUT_DIRECTION_LTR

        binding.clNotSet.setOnClickListener { showAddHelp() }
        setupLangDropdown()

        binding.ivBack.setOnClickListener { finish() }
        binding.ivSave.setOnClickListener { onSave() }

        // Live preview reacts to every control.
        binding.rgTheme.setOnCheckedChangeListener { _, _ -> renderPreview() }
        binding.sliderOpacity.addOnChangeListener { _, value, _ ->
            updateOpacityLabel(value.toInt())
            previewRoot?.let { applyPreviewOpacity(it, value.toInt()) }
        }
        updateOpacityLabel(binding.sliderOpacity.value.toInt())

        resolveTargetAndInit()
    }

    override fun onResume() {
        super.onResume()
        // MainActivity now switches theme/locale in place underneath this screen (its site
        // watcher keeps running); if that happened while we were open, our inflated theme
        // and strings are stale — recreate this transient screen from the fresh prefs.
        val prefTheme = sharedPref.getString(PREF_KEY_APP_THEME, null) ?: "light"
        val prefLang = sharedPref.getString(PREF_KEY_LANG, "en") ?: "en"
        if (prefTheme != appliedThemeName || prefLang != lang) recreate()
    }

    /**
     * Resolve the single widget to edit. Launched from add/reconfigure it's the supplied id;
     * opened in-app it's the only widget, or one the user picks — never "all of them", so
     * editing in-app can't silently clobber other widgets' independent settings.
     */
    private fun resolveTargetAndInit() {
        if (appWidgetId != AppWidgetManager.INVALID_APPWIDGET_ID) {
            editWidgetId = appWidgetId
            initControls()
            return
        }
        val ids = MyWidgetProvider.appWidgetIds(this)
        when {
            ids.isEmpty() -> {
                binding.clNotSet.isVisible = true
                initControls()
            }
            ids.size == 1 -> {
                editWidgetId = ids[0]
                initControls()
            }
            else -> showWidgetPicker(ids)
        }
    }

    /** Let the user choose which placed widget to edit (in-app, multiple widgets). */
    private fun showWidgetPicker(ids: IntArray) {
        val labels = ids.map { id ->
            WidgetPrefs.projectTitle(this, id).ifBlank { getString(R.string.widget_unconfigured) }
        }.toTypedArray()
        MaterialAlertDialogBuilder(this, R.style.DarkAlertDialog)
            .setTitle(getString(R.string.widget_pick))
            .setItems(labels) { _, which ->
                editWidgetId = ids[which]
                initControls()
            }
            .setOnCancelListener { finish() }
            .show()
    }

    /** Seed the controls + preview from the resolved widget (or defaults when there are none). */
    private fun initControls() {
        val id = editWidgetId.takeIf { it != AppWidgetManager.INVALID_APPWIDGET_ID }
        preselect(id)
        renderPreview()
        loadSites(id)
    }

    private fun preselect(id: Int?) {
        binding.rgTheme.check(
            when (if (id != null) WidgetPrefs.themeSetting(this, id) else THEME_SYSTEM) {
                THEME_LIGHT -> R.id.rb_theme_light
                THEME_DARK -> R.id.rb_theme_dark
                else -> R.id.rb_theme_system
            }
        )
        selectedLangValue = if (id != null) WidgetPrefs.langSetting(this, id) else LANG_SYSTEM
        val langIndex = langValues.indexOf(selectedLangValue).takeIf { it >= 0 } ?: 0
        selectedLangValue = langValues[langIndex]
        binding.dropLang.setText(langLabels()[langIndex], false)
        val alpha = if (id != null) WidgetPrefs.alpha(this, id) else WIDGET_ALPHA_DEFAULT
        binding.sliderOpacity.value = alpha.coerceIn(0, 100).toFloat()
    }

    private fun selectedTheme(): String = when (binding.rgTheme.checkedRadioButtonId) {
        R.id.rb_theme_light -> THEME_LIGHT
        R.id.rb_theme_dark -> THEME_DARK
        else -> THEME_SYSTEM
    }

    private fun selectedLang(): String = selectedLangValue

    private fun langLabels(): List<String> =
        listOf(getString(R.string.system), getString(R.string.persian), getString(R.string.english))

    private fun setupLangDropdown() {
        val adapter = ArrayAdapter(this, R.layout.row_dropdown_site, R.id.tv_dropdown, langLabels())
        binding.dropLang.setAdapter(adapter)
        binding.dropLang.setOnItemClickListener { _, _, position, _ ->
            selectedLangValue = langValues.getOrElse(position) { LANG_SYSTEM }
            renderPreview()
        }
    }

    private fun onSave() {
        if (editWidgetId == AppWidgetManager.INVALID_APPWIDGET_ID) {
            finish()
            return
        }
        val current = sites
        if (current.isNullOrEmpty()) return
        val site = current.getOrNull(selectedPosition) ?: return
        val projectId = site.id ?: return
        val title = site.title ?: ""

        // Save to ONLY the widget being edited — never overwrite other widgets' settings.
        WidgetPrefs.save(
            this, editWidgetId, projectId, title,
            selectedTheme(), selectedLang(), binding.sliderOpacity.value.toInt()
        )

        MyWidgetProvider.fetchAndUpdateWidget(applicationContext)

        if (appWidgetId != AppWidgetManager.INVALID_APPWIDGET_ID) {
            setResult(
                RESULT_OK,
                Intent().putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
            )
        }
        finish()
    }

    private fun loadSites(preferId: Int?) {
        CoroutineScope(Dispatchers.IO).launch {
            val loaded = fetchSites()
            runOnUiThread {
                binding.pbSites.visibility = View.GONE
                binding.textInputLayout.visibility = View.VISIBLE
                if (loaded == null) {
                    showSitesMessage(R.string.widget_sites_error)
                    return@runOnUiThread
                }
                if (loaded.isEmpty()) {
                    showSitesMessage(R.string.widget_sites_empty)
                    return@runOnUiThread
                }
                binding.tvSitesError.visibility = View.GONE

                sites = loaded
                val titles = loaded.map { it.title }
                val ids = loaded.map { it.id }
                val adapter = ArrayAdapter(
                    this@WidgetSettingActivity, R.layout.row_dropdown_site, R.id.tv_dropdown, titles
                )
                binding.dropSites.setAdapter(adapter)

                val savedId = preferId?.let { WidgetPrefs.projectId(this@WidgetSettingActivity, it) } ?: ""
                val index = ids.indexOf(savedId).takeIf { it >= 0 } ?: 0
                binding.dropSites.setText(titles[index], false)
                selectedPosition = index
                renderPreview()

                binding.dropSites.setOnItemClickListener { _, _, position, _ ->
                    val item = adapter.getItem(position)
                    val i = titles.indexOf(item)
                    if (i != -1) selectedPosition = i
                    renderPreview()
                }
            }
        }
    }

    /** The dropdown can't explain itself; say why it is empty instead of failing silently. */
    private fun showSitesMessage(resId: Int) {
        binding.tvSitesError.setText(resId)
        binding.tvSitesError.visibility = View.VISIBLE
    }

    /** null = no session or the request failed; empty = the account really has no projects. */
    private suspend fun fetchSites(): List<WebsiteModel>? {
        if (!FetchDataHelper.hasSession()) return null
        return try {
            FetchDataHelper.getWebsites()
        } catch (_: Exception) {
            null
        }
    }

    // ---- live preview -------------------------------------------------------

    private fun previewLocale(): Locale = when (selectedLang()) {
        "fa" -> Locale("fa")
        "en" -> Locale("en")
        else -> resources.configuration.locales[0]
    }

    private fun previewIsLight(): Boolean = when (selectedTheme()) {
        THEME_LIGHT -> true
        THEME_DARK -> false
        else -> (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_NO
    }

    private fun localizedContext(locale: Locale): Context {
        val config = Configuration(resources.configuration)
        config.setLocale(locale)
        return createConfigurationContext(config)
    }

    /** Pins a Toolbar child to an absolute horizontal side (the Toolbar is forced LTR). */
    private fun setToolbarGravity(view: View, horizontalGravity: Int) {
        val lp = view.layoutParams as Toolbar.LayoutParams
        lp.gravity = horizontalGravity or Gravity.CENTER_VERTICAL
        view.layoutParams = lp
    }

    /** Re-inflate the previewed widget for the current theme/language/project. */
    private fun renderPreview() {
        val isLight = previewIsLight()
        val locale = previewLocale()
        val ctx = localizedContext(locale)
        val layoutRes = if (isLight) R.layout.widget_layout_light else R.layout.widget_layout_dark

        val density = resources.displayMetrics.density
        val widgetW = (WIDGET_PREVIEW_WIDTH_DP * density).toInt()
        val widgetH = (WIDGET_PREVIEW_HEIGHT_DP * density).toInt()

        binding.previewContainer.removeAllViews()
        val root = LayoutInflater.from(ctx).inflate(layoutRes, binding.previewContainer, false)
        // The real widget is drawn LTR by the launcher host even for a Persian widget, so
        // force the preview LTR too (localized STRINGS still come from `ctx`/`locale`). This
        // keeps the fa preview identical to the actually-placed fa widget.
        root.layoutDirection = View.LAYOUT_DIRECTION_LTR
        binding.previewContainer.addView(
            root,
            FrameLayout.LayoutParams(widgetW, widgetH, Gravity.LEFT or Gravity.TOP)
        )
        previewRoot = root
        populatePreview(root, ctx, locale)
        applyPreviewOpacity(root, binding.sliderOpacity.value.toInt())

        // Scale the natural-size widget to fit the preview width (1:1 aspect, no stretch).
        binding.previewContainer.post {
            val avail = binding.previewContainer.width
            if (avail <= 0) return@post
            val scale = avail.toFloat() / widgetW
            root.pivotX = 0f
            root.pivotY = 0f
            root.scaleX = scale
            root.scaleY = scale
            val lp = binding.previewContainer.layoutParams
            lp.height = (widgetH * scale).toInt()
            binding.previewContainer.layoutParams = lp
        }
    }

    private fun previewTitle(): String =
        sites?.getOrNull(selectedPosition)?.title?.takeIf { it.isNotBlank() } ?: "example.com"

    private fun populatePreview(root: View, ctx: Context, locale: Locale) {
        root.findViewById<View>(R.id.pb)?.visibility = View.GONE
        root.findViewById<View>(R.id.refresh_button)?.visibility = View.VISIBLE

        root.findViewById<TextView>(R.id.website)?.text = previewTitle()
        root.findViewById<TextView>(R.id.updated_time)?.text =
            ctx.getString(R.string.widget_status_updated, "18:56").localizeDigits(locale)
        root.findViewById<TextView>(R.id.textView2)?.text = ctx.getString(R.string.widget_realtime)
        root.findViewById<TextView>(R.id.textView3)?.text = ctx.getString(R.string.widget_yesterday)
        root.findViewById<TextView>(R.id.textView4)?.text = ctx.getString(R.string.widget_today)
        root.findViewById<TextView>(R.id.count_relatime)?.text = "253".localizeDigits(locale)
        root.findViewById<TextView>(R.id.count_today)?.text = "24.8K".localizeDigits(locale)
        root.findViewById<TextView>(R.id.count_yesterday)?.text = "22.3K".localizeDigits(locale)
        root.findViewById<TextView>(R.id.growth_percent)?.text = "10%".localizeDigits(locale)
        root.findViewById<View>(R.id.perce)?.setBackgroundResource(R.drawable.curv_green)
        root.findViewById<ImageView>(R.id.iv_growth)?.setImageResource(R.drawable.ic_trend_up)

        val days =
            if (locale.language == "fa") arrayOf("ش", "ی", "د", "س", "چ", "پ", "ج")
            else arrayOf("Sa", "Su", "Mo", "Tu", "We", "Th", "Fr")
        val counts = arrayOf("22.5K", "25.3K", "24.8K", "22.3K", "25.5K", "24.7K", "25.2K")
        val levels = intArrayOf(1, 2, 2, 3, 1, 2, 2)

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
            root.findViewById<TextView>(dayIds[i])?.text = days[i]
            root.findViewById<TextView>(countIds[i])?.text = counts[i].localizeDigits(locale)
            for (j in 0..4) {
                root.findViewById<View>(barIds[i][j])?.visibility =
                    if (j == levels[i]) View.VISIBLE else View.GONE
            }
        }
    }

    private fun applyPreviewOpacity(root: View, alphaPercent: Int) {
        val bg = root.findViewById<ImageView>(R.id.widget_bg) ?: return
        bg.imageAlpha = (alphaPercent.coerceIn(0, 100) * 255) / 100
    }

    private fun updateOpacityLabel(alphaPercent: Int) {
        binding.tvOpacityValue.text = "${alphaPercent.coerceIn(0, 100)}%"
    }

    private fun showAddHelp() {
        MaterialAlertDialogBuilder(this, R.style.DarkAlertDialog)
            .setTitle(getString(R.string.widget_add))
            .setMessage(getString(R.string.widget_add_desc))
            .setPositiveButton(getString(R.string.ok)) { dialog, _ -> dialog.dismiss() }
            .show().apply {
                getButton(AlertDialog.BUTTON_POSITIVE)?.setTextColor(
                    ContextCompat.getColor(context, R.color.orange)
                )
            }
    }
}

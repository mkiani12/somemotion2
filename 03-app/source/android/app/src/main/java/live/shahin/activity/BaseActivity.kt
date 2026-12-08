package live.shahin.activity

import android.annotation.SuppressLint
import android.content.Context
import android.content.SharedPreferences
import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowInsets
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import live.shahin.BuildConfig
import live.shahin.PREF_KEY_APP_THEME
import live.shahin.PREF_KEY_BASE
import live.shahin.PREF_KEY_LANG
import live.shahin.R
import java.util.Locale

open class BaseActivity : AppCompatActivity() {
    internal lateinit var sharedPref: SharedPreferences
    lateinit var lang: String

    /** Theme name this activity was created with — lets subclasses detect staleness. */
    protected lateinit var appliedThemeName: String

    override fun attachBaseContext(newBase: Context) {
        sharedPref = newBase.getSharedPreferences(PREF_KEY_BASE, MODE_PRIVATE)
        lang = sharedPref.getString(PREF_KEY_LANG, "en") ?: "en"
        val config = setAppLocale(newBase, lang)
        val context = newBase.createConfigurationContext(config)
        super.attachBaseContext(context)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val themeName = sharedPref.getString(PREF_KEY_APP_THEME, null) ?: "light"
        appliedThemeName = themeName
        val themeRes =
            if (themeName == "light") R.style.Theme_Shahin_Light else R.style.Theme_Shahin_Dark
        setTheme(themeRes)
        window.decorView.post {
            if (BuildConfig.SHOW_SYSTEM_BARS) {
                showSystemUI()
            } else {
                hideSystemUI()
            }
        }
    }

    @Suppress("DEPRECATION")
    private fun hideSystemUI() {
        // Without this, hiding the status bar letterboxes the punch-hole/notch area as a
        // dead black band; SHORT_EDGES lets the window extend into it so the themed
        // status-bar spacer paints that strip instead.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            window.attributes = window.attributes.apply {
                layoutInDisplayCutoutMode =
                    WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES
            }
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            window.setDecorFitsSystemWindows(false)
            ViewCompat.getWindowInsetsController(window.decorView)?.let { controller ->
                controller.hide(WindowInsetsCompat.Type.systemBars())
                controller.systemBarsBehavior =
                    WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                controller.isAppearanceLightStatusBars = false
            }
        } else {
            window.decorView.systemUiVisibility =
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
                        View.SYSTEM_UI_FLAG_FULLSCREEN or
                        View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
                        View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or
                        View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION or
                        View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        }
    }

    @Suppress("DEPRECATION")
    private fun showSystemUI() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            window.setDecorFitsSystemWindows(true)
            window.insetsController?.show(WindowInsets.Type.systemBars())
        } else {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        }
    }

    @SuppressLint("DiscouragedApi", "InternalInsetResource")
    fun getStatusBarHeight(): Int {
        val resourceId = resources.getIdentifier("status_bar_height", "dimen", "android")
        return if (resourceId > 0) resources.getDimensionPixelSize(resourceId) else 0
    }

    /**
     * Sizes a top spacer to the status-bar height ONLY while the app is genuinely
     * fullscreen (system status bar hidden and content edge-to-edge). On devices where
     * immersive hide is unsupported or the system keeps the bar visible (e.g. older
     * One UI), the spacer collapses and the window falls back to fitting system windows,
     * so there is never a doubled "toolbar space" band at the top.
     */
    protected fun bindStatusBarSpacer(spacer: View) {
        fun apply(insets: WindowInsetsCompat?) {
            val statusHidden =
                insets?.isVisible(WindowInsetsCompat.Type.statusBars())?.not() ?: false
            val height = if (!BuildConfig.SHOW_SYSTEM_BARS && statusHidden) getStatusBarHeight() else 0
            if (spacer.layoutParams.height != height) {
                spacer.layoutParams.height = height
                spacer.requestLayout()
            }
            // Keep the fit mode in lockstep with the ACTUAL bar state (both directions —
            // the hide is async, so callbacks can arrive in either order): bar visible →
            // system insets the content; bar hidden → edge-to-edge with our spacer band.
            if (!BuildConfig.SHOW_SYSTEM_BARS && Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                window.setDecorFitsSystemWindows(!statusHidden)
            }
        }
        ViewCompat.setOnApplyWindowInsetsListener(window.decorView) { _, insets ->
            apply(insets)
            insets
        }
        // Initial pass in case the insets were dispatched before the listener attached.
        window.decorView.post { apply(ViewCompat.getRootWindowInsets(window.decorView)) }
    }

    fun setAppLocale(context: Context, language: String): Configuration {
        val locale = Locale(language)
        Locale.setDefault(locale)

        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)

        context.resources.updateConfiguration(config, context.resources.displayMetrics)
        return config
    }
}
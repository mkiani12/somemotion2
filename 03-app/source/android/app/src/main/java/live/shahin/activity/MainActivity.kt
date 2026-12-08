package live.shahin.activity

import android.animation.Animator
import android.animation.Animator.AnimatorListener
import android.animation.ValueAnimator
import android.annotation.SuppressLint
import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.ContextThemeWrapper
import android.view.GestureDetector
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.webkit.CookieManager
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.LinearLayout
import android.widget.PopupWindow
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.ConstraintSet
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.view.isVisible
import androidx.databinding.DataBindingUtil
import androidx.interpolator.view.animation.FastOutSlowInInterpolator
import androidx.transition.ChangeBounds
import androidx.transition.TransitionManager
import androidx.viewpager2.widget.ViewPager2
import com.google.android.gms.auth.api.phone.SmsRetriever
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import live.shahin.BuildConfig
import live.shahin.IntroAdapter
import live.shahin.MyWidgetProvider
import live.shahin.PREF_KEY_APP_THEME
import live.shahin.PREF_KEY_FIRST_OPEN
import live.shahin.PREF_KEY_LANG
import live.shahin.PREF_KEY_PROJECT_ID
import live.shahin.PREF_KEY_PROJECT_TITLE
import live.shahin.R
import live.shahin.store.StorePolicy
import live.shahin.data.FetchDataHelper
import live.shahin.data.FetchDataHelper.getStatics
import live.shahin.data.SessionExpiredException
import live.shahin.databinding.ActivityMainBinding
import live.shahin.helper.AnalyticsHelper.trackEvent
import live.shahin.helper.AnimHelper
import live.shahin.helper.FaviconHelper.downloadSiteBitmap
import live.shahin.helper.FaviconHelper.loadBitmapFromInternalStorage
import live.shahin.helper.FaviconHelper.saveBitmapToInternalStorage
import live.shahin.helper.InternetHelper.isInternetAvailable
import live.shahin.helper.SmsBroadcastReceiver
import java.text.SimpleDateFormat
import java.util.Date
import java.net.URLDecoder
import java.util.Locale

// Oldest Chromium major the site's JS bundle runs on (needs Array.prototype.at & friends).
private const val MIN_WEBVIEW_MAJOR = 92

// Installed in the WebView after each page load: watches the site's `theme` cookie and
// the reactive <html lang> attribute, forwarding live theme/locale changes to the
// AndroidApp bridge instantly. Both fire only on CHANGE, so re-injection is loop-safe.
private const val SITE_STATE_WATCH_JS = """
(function(){
  if (window.__shahinStateWatch) return;
  window.__shahinStateWatch = true;
  function curTheme(){ var m=document.cookie.match(/(?:^|; )theme=([^;]+)/); if(!m) return null; try{return JSON.parse(decodeURIComponent(m[1])).currentTheme;}catch(e){return null;} }
  var lastTheme=curTheme();
  var lastLang=document.documentElement.lang||null;
  setInterval(function(){
    var c=curTheme();
    if(c&&c!==lastTheme){ lastTheme=c; if(window.AndroidApp&&AndroidApp.onThemeChange){AndroidApp.onThemeChange(c);} }
    var l=document.documentElement.lang;
    if(l&&l!==lastLang){ lastLang=l; if(window.AndroidApp&&AndroidApp.onLanguageChange){AndroidApp.onLanguageChange(l);} }
  }, 1000);
})();
"""

class MainActivity : BaseActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var animListener: AnimatorListener

    /** Theme currently applied to this activity's live views (in-place switching). */
    private var appliedTheme: String? = null

    /** True while we navigate the WebView to a new locale prefix — suppresses the
     *  site-locale sync until the new page commits, so a stale cookie can't revert it. */
    private var pendingLocaleNav = false

    private var statusBarAnimator: ValueAnimator? = null

    private var smsReceiver: SmsBroadcastReceiver? = null

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        binding.webView.saveState(outState)
    }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        // Resolve the site's theme and locale from their cookies BEFORE the themed window
        // is built (cookies are readable natively, no loaded page needed), so the first
        // inflation already uses the right theme, strings and layout direction.
        syncAppThemeFromSite()
        syncAppLocaleFromSite()
        super.onCreate(savedInstanceState)
        appliedTheme = sharedPref.getString(PREF_KEY_APP_THEME, null) ?: "light"
        binding = DataBindingUtil.setContentView(this@MainActivity, R.layout.activity_main)
        bindStatusBarSpacer(binding.statusBarBackground)

        binding.webView.settings.javaScriptEnabled = true
        binding.webView.settings.domStorageEnabled = true
        binding.webView.settings.cacheMode = WebSettings.LOAD_DEFAULT
        binding.webView.settings.useWideViewPort = true
        // Never load HTTP resources on the HTTPS page — prevents a downgrade that could put the
        // session cookie on the wire. The site is remote HTTPS, so file/content access is unneeded.
        binding.webView.settings.mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
        binding.webView.settings.allowFileAccess = false
        binding.webView.settings.allowContentAccess = false
        binding.webView.settings.userAgentString += " ShahinApp/${BuildConfig.VERSION_NAME} (Android; ${Build.MODEL})"

        binding.webView.setLayerType(View.LAYER_TYPE_HARDWARE, null)
        binding.webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                // Store builds sell nothing: the web panel hides every purchase
                // there, and this backstop never opens a payment gateway.
                if (StorePolicy.blocksPaymentGateway(BuildConfig.STORE_CHANNEL, request?.url?.host)) {
                    trackEvent("PaymentGatewayBlocked", mapOf("host" to request?.url?.host.toString()))
                    Toast.makeText(this@MainActivity, R.string.billing_gateway_blocked, Toast.LENGTH_LONG).show()
                    return true
                }
                return false
            }

            override fun onReceivedError(
                view: WebView?,
                request: WebResourceRequest?,
                error: WebResourceError?
            ) {
                trackEvent(
                    "WebViewError",
                    mapOf("description" to error?.description.toString())
                )
                if (request?.isForMainFrame == true)
                    showError()
            }

            override fun onReceivedHttpError(
                view: WebView?,
                request: WebResourceRequest?,
                errorResponse: WebResourceResponse?
            ) {
                if (request?.isForMainFrame == true)
                    showError()
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                pendingLocaleNav = false
                // Re-arm the SMS Retriever 5-minute window whenever an auth
                // page loads — the onCreate arm can lapse before the user
                // reaches the OTP step.
                if (url?.contains("/auth/") == true) startOtpListener()
                // The site stores its theme in a cookie and its locale in the URL prefix /
                // i18n cookie; match the app chrome to both and install a JS watcher so
                // live toggles update the app instantly — all in place, no recreate.
                applySiteThemeIfChanged()
                applySiteLocaleIfChanged()
                view?.evaluateJavascript(SITE_STATE_WATCH_JS, null)
                // Covers login flows where the JS bridge never fires (e.g. already-authed
                // redirect straight to the dashboard) — no widget refresh here, just the button.
                updateWidgetButton()
            }
        }
        binding.webView.webChromeClient = object : WebChromeClient() {}
        val isFirstOpen = sharedPref.getBoolean(PREF_KEY_FIRST_OPEN, true)
        if (isFirstOpen) {
            binding.clIntro.visibility = View.VISIBLE
            binding.animFirst.visibility = View.GONE

            binding.vp.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    val last = (binding.vp.adapter?.itemCount ?: 1) - 1
                    binding.ivNext.isVisible = position != last
                    binding.tvClose.isVisible = position != last
                    binding.tvStart.isVisible = position == last
                }
            })
            binding.tvStart.setOnClickListener {
                sharedPref.edit().putBoolean(PREF_KEY_FIRST_OPEN, false).apply()
                AnimHelper.animateExitToLeft(binding.clIntro)
            }
            binding.tvClose.setOnClickListener { binding.tvStart.performClick() }

            binding.ivNext.setOnClickListener {
                binding.vp.setCurrentItem(binding.vp.currentItem + 1, true)
            }
            binding.vp.setPageTransformer { page, position ->
                val title = page.findViewById<TextView>(R.id.textView7)
                val desc = page.findViewById<TextView>(R.id.textView8)
                val pageWidth = page.width
                title.translationX = -position * (pageWidth * 0.5f)
                desc.translationX = -position * (pageWidth * 1.4f)
            }

            applyIntroLocale()
            binding.webView.loadUrl(BuildConfig.PWA_URL)
        } else if (savedInstanceState == null) {
            binding.clIntro.visibility = View.GONE
            binding.animFirst.apply {
                visibility = View.VISIBLE
                repeatCount = 0
                speed = 3.5f
                playAnimation()
                addAnimatorListener(object : AnimatorListener {
                    override fun onAnimationEnd(animation: Animator) {
                        AnimHelper.animateExitToTop(this@apply)
                    }

                    override fun onAnimationStart(animation: Animator) {}
                    override fun onAnimationCancel(animation: Animator) {}
                    override fun onAnimationRepeat(animation: Animator) {}
                })
            }
            binding.webView.loadUrl(BuildConfig.PWA_URL)
        } else {
            binding.webView.restoreState(savedInstanceState)
        }

        binding.webView.addJavascriptInterface(object {
            // The build's store channel: `direct`, `bazaar` or `myket`. The web
            // panel hides every purchase unless it reads `direct`
            // (apps/front-cp/app/utils/storeChannel.ts).
            @JavascriptInterface
            fun getChannel(): String = BuildConfig.STORE_CHANNEL

            @JavascriptInterface
            fun onLoginSuccess(jwt: String?, refresh: String?) {
                // The session lives only in the WebView's app-private, HttpOnly cookie store;
                // we never persist the token ourselves. Just refresh the widget on login.
                onLoggedIn()
            }

            @JavascriptInterface
            fun onThemeChange(theme: String) {
                if (theme != "dark" && theme != "light") return
                if (theme == sharedPref.getString(PREF_KEY_APP_THEME, null)) return
                sharedPref.edit().putString(PREF_KEY_APP_THEME, theme).apply()
                runOnUiThread { applyAppTheme(theme, animated = true) }
            }

            @JavascriptInterface
            fun onLanguageChange(language: String?) {
                val newLang = language?.lowercase() ?: return
                if (newLang != "fa" && newLang != "en") return
                // Loop breaker: the site echoing back the language we just applied is a no-op.
                if (newLang == sharedPref.getString(PREF_KEY_LANG, "en")) return
                sharedPref.edit().putString(PREF_KEY_LANG, newLang).apply()
                runOnUiThread { applyAppLocale(newLang, animated = true) }
            }

        }, "AndroidApp")

        animListener = object : AnimatorListener {
            override fun onAnimationEnd(animation: Animator) {
                binding.clFail.visibility = View.GONE
            }

            override fun onAnimationStart(animation: Animator) {}

            override fun onAnimationCancel(animation: Animator) {}

            override fun onAnimationRepeat(animation: Animator) {}
        }

        binding.animNoNet.repeatCount = 0
        try {
            packageManager.getPackageInfo("com.google.android.webview", 0).versionName
        } catch (e: PackageManager.NameNotFoundException) {
            Toast.makeText(this, "WebView Not Installed", Toast.LENGTH_LONG).show()
            return
        }
        promptWebViewUpdateIfOutdated()

        binding.ivWidget.setOnClickListener {
            startActivity(Intent(this, WidgetSettingActivity::class.java))
        }
        installWidgetButtonScrollBehavior()
        // Deterministic corner (en → bottom-right, fa → bottom-left) independent of the
        // inflation-time layout direction, so live locale switches just re-run this.
        positionWidgetButton(animated = false)

        // Gesture-back navigates the WebView history; falls through to finish when exhausted.
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (binding.webView.canGoBack()) {
                    binding.webView.goBack()
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                    isEnabled = true
                }
            }
        })

        // Pull-to-refresh is disabled: it fires a full WebView.reload() whenever the WebView's
        // own scrollY is 0, which hijacks scrolling any in-page overlay (nav drawer, bottom
        // sheet, dialog) back up — those scroll inside the DOM, so scrollY stays 0. The site
        // is a realtime SPA that refreshes itself, so a manual full reload isn't needed.
        binding.swipeRefreshLayout.isEnabled = false

        binding.clRefresh.setOnClickListener {
            binding.webView.loadUrl(BuildConfig.PWA_URL)
            binding.webView.visibility = View.VISIBLE
            binding.animNoNet.apply {
                removeAnimatorListener(animListener)
                frame = 109
                setMinAndMaxFrame(109, 150)
                playAnimation()
                addAnimatorListener(animListener)
            }
        }
        binding.ivLanguage.setOnClickListener { showLanguageDropdown(binding.ivLanguage) }

        startOtpListener()
        // If the WebView already holds a live site session, refresh the widget on open.
        if (FetchDataHelper.hasSession()) {
            checkProjects()
        }
        updateWidgetButton()
    }

    private fun onLoggedIn() {
        updateWidgetButton()
        checkProjects()
    }

    /**
     * Scroll-away behavior for the widget-settings button, installed unconditionally so it
     * survives activity recreation (theme/locale changes). Session-gated inside the callback:
     * a scroll can never summon the button before login.
     */
    @SuppressLint("ClickableViewAccessibility")
    private fun installWidgetButtonScrollBehavior() {
        val gestureDetector =
            GestureDetector(this, object : GestureDetector.SimpleOnGestureListener() {
                override fun onScroll(
                    e1: MotionEvent?,
                    e2: MotionEvent,
                    distanceX: Float,
                    distanceY: Float
                ): Boolean {
                    if (!FetchDataHelper.hasSession()) {
                        return super.onScroll(e1, e2, distanceX, distanceY)
                    }
                    if (distanceY > 0) {
                        // INVISIBLE, not GONE: GONE is reserved for the no-session state.
                        binding.ivWidget.animate().alpha(0f).scaleX(0f).scaleY(0f)
                            .setDuration(150)
                            .withEndAction {
                                binding.ivWidget.visibility = View.INVISIBLE
                            }.start()
                    } else {
                        showWidgetButton(animated = true)
                    }
                    return super.onScroll(e1, e2, distanceX, distanceY)
                }
            })

        binding.webView.setOnTouchListener { _, event -> gestureDetector.onTouchEvent(event) }
    }

    /**
     * Single source of truth for the widget-settings button: visible iff the WebView holds
     * a site session. Called from onCreate/onResume/onPageFinished/JS-bridge login so the
     * button survives recreate() (theme or locale change) in any scroll/animation state.
     */
    private fun updateWidgetButton() {
        runOnUiThread {
            if (FetchDataHelper.hasSession()) {
                showWidgetButton(animated = false)
            } else {
                binding.ivWidget.animate().cancel()
                binding.ivWidget.visibility = View.GONE
            }
        }
    }

    /**
     * Shows the button at full alpha/scale. cancel() suppresses a pending hide animation's
     * withEndAction, so a re-show can't be stomped by a racing scroll-hide.
     */
    private fun showWidgetButton(animated: Boolean) {
        binding.ivWidget.animate().cancel()
        binding.ivWidget.visibility = View.VISIBLE
        if (animated) {
            binding.ivWidget.animate().alpha(1f).scaleX(1f).scaleY(1f)
                .setDuration(150)
                .start()
        } else {
            binding.ivWidget.alpha = 1f
            binding.ivWidget.scaleX = 1f
            binding.ivWidget.scaleY = 1f
        }
    }

    private fun showError() {
        binding.webView.stopLoading()
        binding.webView.visibility = View.GONE
        binding.clFail.visibility = View.VISIBLE
        binding.animNoNet.apply {
            removeAnimatorListener(animListener)
            frame = 0
            setMinAndMaxFrame(0, 75)
            playAnimation()
        }
    }

    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        if (event.keyCode == KeyEvent.KEYCODE_BACK && event.action == KeyEvent.ACTION_DOWN) {
            if (binding.webView.canGoBack()) {
                binding.webView.goBack()
                return true
            }
        }
        return super.dispatchKeyEvent(event)
    }

    private fun checkProjects() {
        // Each widget is configured independently (project/theme/language/transparency)
        // via WidgetSettingActivity, so just refresh all placed widgets.
        MyWidgetProvider.fetchAndUpdateWidget(applicationContext)
    }

    override fun onResume() {
        super.onResume()
        applySiteThemeIfChanged()
        applySiteLocaleIfChanged()
        updateWidgetButton()
        // Returning to the app (e.g. from the SMS app) may be past the
        // original retrieval window — re-arm if we're on an auth page.
        if (binding.webView.url?.contains("/auth/") == true) startOtpListener()
    }

    override fun onDestroy() {
        smsReceiver?.let { unregisterReceiver(it) }
        smsReceiver = null
        super.onDestroy()
    }

    /**
     * Sync the stored app theme to the site's cookie theme WITHOUT recreating. Used on the
     * pre-inflation path (start of onCreate) so the first render already uses the right theme.
     */
    private fun syncAppThemeFromSite() {
        val site = siteTheme() ?: return
        if (site != sharedPref.getString(PREF_KEY_APP_THEME, null)) {
            sharedPref.edit().putString(PREF_KEY_APP_THEME, site).apply()
        }
    }

    /**
     * Match the app chrome (status-bar ribbon, etc.) to the site's current light/dark theme.
     * After the pre-inflation sync this no-ops on the common launch path; genuine changes
     * are applied IN PLACE with a crossfade — never a recreate, so no blink.
     */
    private fun applySiteThemeIfChanged() {
        val site = siteTheme() ?: return
        if (site != sharedPref.getString(PREF_KEY_APP_THEME, null)) {
            sharedPref.edit().putString(PREF_KEY_APP_THEME, site).apply()
            runOnUiThread { applyAppTheme(site, animated = true) }
        }
    }

    /**
     * In-place theme switch: mutates the activity theme (so later popup/dialog inflations
     * resolve the right attrs) and crossfades the only theme-bound native view — the
     * status-bar ribbon. The WebView content re-themes itself.
     */
    private fun applyAppTheme(themeName: String, animated: Boolean) {
        if (themeName == appliedTheme) return
        appliedTheme = themeName
        val styleRes =
            if (themeName == "light") R.style.Theme_Shahin_Light else R.style.Theme_Shahin_Dark
        theme.applyStyle(styleRes, true)

        val ta = ContextThemeWrapper(this, styleRes)
            .obtainStyledAttributes(intArrayOf(R.attr.attr_statusBarColor))
        val target = ta.getColor(0, 0)
        ta.recycle()

        statusBarAnimator?.cancel()
        val from = (binding.statusBarBackground.background as? ColorDrawable)?.color ?: target
        if (animated && from != target) {
            statusBarAnimator = ValueAnimator.ofArgb(from, target).apply {
                duration = 250
                addUpdateListener {
                    binding.statusBarBackground.setBackgroundColor(it.animatedValue as Int)
                }
                start()
            }
        } else {
            binding.statusBarBackground.setBackgroundColor(target)
        }
        window.statusBarColor = target
        // Only matters for SHOW_SYSTEM_BARS builds; hidden-bars builds force dark icons anyway.
        WindowInsetsControllerCompat(window, window.decorView)
            .isAppearanceLightStatusBars = themeName == "light"
    }

    /**
     * In-place locale switch: updates the activity resources, slides the widget button to
     * its locale corner, and refreshes the few locale-bound native texts — no recreate.
     */
    private fun applyAppLocale(newLang: String, animated: Boolean) {
        if (newLang == lang) return
        lang = newLang
        setAppLocale(this, newLang)
        positionWidgetButton(animated)
        refreshLocaleBoundUi()
    }

    /** en → bottom-right, fa → bottom-left. Physical anchors: immune to the inflation-time
     *  layout direction, so it works for live switches without recreating. */
    private fun positionWidgetButton(animated: Boolean) {
        binding.ivWidget.animate().cancel()
        val root = binding.root as ConstraintLayout
        val cs = ConstraintSet().apply { clone(root) }
        cs.clear(R.id.iv_widget, ConstraintSet.START)
        cs.clear(R.id.iv_widget, ConstraintSet.END)
        cs.clear(R.id.iv_widget, ConstraintSet.LEFT)
        cs.clear(R.id.iv_widget, ConstraintSet.RIGHT)
        val margin = (16 * resources.displayMetrics.density).toInt()
        if (lang == "fa") {
            cs.connect(R.id.iv_widget, ConstraintSet.LEFT, ConstraintSet.PARENT_ID, ConstraintSet.LEFT, margin)
        } else {
            cs.connect(R.id.iv_widget, ConstraintSet.RIGHT, ConstraintSet.PARENT_ID, ConstraintSet.RIGHT, margin)
        }
        if (animated) {
            TransitionManager.beginDelayedTransition(root, ChangeBounds().apply {
                duration = 300
                interpolator = FastOutSlowInInterpolator()
                addTarget(binding.ivWidget)
            })
        }
        cs.applyTo(root)
        updateWidgetButton()
    }

    /** Re-binds the locale-bound native texts that can be on screen (error overlay, intro). */
    private fun refreshLocaleBoundUi() {
        binding.textView6.text = getString(R.string.no_internet_desc)
        binding.textView5.text = getString(R.string.no_internet_button)
        if (binding.clIntro.isVisible) applyIntroLocale()
    }

    /** (Re)binds the intro pager for the current locale: copy, swipe direction, next arrow. */
    private fun applyIntroLocale() {
        binding.vp.layoutDirection =
            if (lang == "fa") View.LAYOUT_DIRECTION_RTL else View.LAYOUT_DIRECTION_LTR
        binding.ivNext.rotation = if (lang == "fa") 180f else 0f
        binding.tvClose.text = getString(R.string.intro_skip_button)
        binding.tvStart.text = getString(R.string.intro_start_button)
        binding.vp.adapter = IntroAdapter(
            isFaLang = lang == "fa",
            actionPre = { binding.vp.setCurrentItem(binding.vp.currentItem - 1, true) },
            actionNext = { binding.vp.setCurrentItem(binding.vp.currentItem + 1, true) })
        binding.dotsIndicator.attachTo(binding.vp)
    }

    /**
     * Follow the site's locale like its theme. URL prefix (/en/, /fa/) is authoritative —
     * the i18n cookie can lag a fresh native switch; suppressed entirely while we're
     * mid-navigation to a new locale prefix.
     */
    private fun applySiteLocaleIfChanged() {
        if (pendingLocaleNav) return
        val site = siteLocaleFromUrl() ?: siteLocale() ?: return
        if (site != sharedPref.getString(PREF_KEY_LANG, "en")) {
            sharedPref.edit().putString(PREF_KEY_LANG, site).apply()
            runOnUiThread { applyAppLocale(site, animated = true) }
        }
    }

    /** Pre-inflation locale sync (cookie only — no page yet). Mirrors syncAppThemeFromSite. */
    private fun syncAppLocaleFromSite() {
        val site = siteLocale() ?: return
        if (site != lang) {
            sharedPref.edit().putString(PREF_KEY_LANG, site).apply()
            lang = site
            setAppLocale(this, site)
        }
    }

    /** Switches the SITE language: seed the i18n cookie, then load the other locale prefix. */
    private fun switchSiteLocale(newLang: String) {
        val cookieManager = CookieManager.getInstance()
        cookieManager.setCookie(BuildConfig.PWA_URL, "i18n_redirected=$newLang; path=/")
        cookieManager.flush()
        pendingLocaleNav = true
        binding.webView.loadUrl(
            swapLocalePrefix(binding.webView.url, newLang) ?: "${BuildConfig.PWA_URL}/$newLang/"
        )
    }

    /** Rewrites the /en/|/fa/ path prefix of [url] to [newLang]; null if not rewritable. */
    private fun swapLocalePrefix(url: String?, newLang: String): String? {
        if (url.isNullOrBlank()) return null
        val uri = Uri.parse(url)
        if (uri.scheme?.startsWith("http") != true) return null
        val segments = uri.pathSegments
        val newPath =
            if (segments.firstOrNull() in listOf("en", "fa")) {
                "/" + (listOf(newLang) + segments.drop(1)).joinToString("/")
            } else {
                "/" + (listOf(newLang) + segments).joinToString("/")
            }
        return uri.buildUpon().path(newPath).build().toString()
    }

    /** Reads the site's theme from its `theme={"currentTheme":"dark|light"}` cookie. */
    private fun siteTheme(): String? {
        val cookies = CookieManager.getInstance().getCookie(BuildConfig.PWA_URL) ?: return null
        val raw = Regex("(?:^|;\\s*)theme=([^;]+)").find(cookies)?.groupValues?.get(1) ?: return null
        val decoded = try { URLDecoder.decode(raw, "UTF-8") } catch (_: Exception) { raw }
        return when {
            decoded.contains("\"currentTheme\":\"dark\"") -> "dark"
            decoded.contains("\"currentTheme\":\"light\"") -> "light"
            else -> null
        }
    }

    /** Reads the site's locale from the plain-string `i18n_redirected` cookie (fa/en). */
    private fun siteLocale(): String? {
        val cookies = CookieManager.getInstance().getCookie(BuildConfig.PWA_URL) ?: return null
        val raw = Regex("(?:^|;\\s*)i18n_redirected=([^;]+)")
            .find(cookies)?.groupValues?.get(1)?.trim() ?: return null
        return raw.takeIf { it == "fa" || it == "en" }
    }

    /** Locale from the WebView URL's /en/|/fa/ path prefix — the site's authoritative state. */
    private fun siteLocaleFromUrl(): String? {
        val url = binding.webView.url ?: return null
        return Regex("^https?://[^/]+/(en|fa)(/|$|\\?|#)").find(url)?.groupValues?.get(1)
    }

    /**
     * Zero-tap OTP via the SMS Retriever API. The 5-minute retrieval window is
     * (re)armed on create and whenever an auth page finishes loading, so it is
     * always live when the user is actually on the OTP screen.
     */
    @SuppressLint("UnspecifiedRegisterReceiverFlag")
    private fun startOtpListener() {
        SmsRetriever.getClient(this).startSmsRetriever()

        if (smsReceiver != null) return
        val receiver = SmsBroadcastReceiver { message -> fillOtpFromSms(message) }
        val filter = IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION)
        // SEND_PERMISSION: only Play services may deliver this broadcast.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(receiver, filter, SmsRetriever.SEND_PERMISSION, null, RECEIVER_EXPORTED)
        } else {
            registerReceiver(receiver, filter, SmsRetriever.SEND_PERMISSION, null)
        }
        smsReceiver = receiver
    }

    private fun fillOtpFromSms(message: String) {
        val code = getOtp(message)
        if (code.isEmpty()) {
            Log.w("ShahinOtp", "OTP SMS received but no 4-8 digit code found")
            return
        }
        // Selector-based on purpose: Vuetify's auto-generated input ids
        // (input-55--0 …) change between site builds and broke the old fill.
        val js = """
    (function() {
        var code = '$code';
        var inputs = Array.prototype.slice.call(document.querySelectorAll(
            '.v-otp-input input, input[autocomplete=one-time-code]'));
        if (!inputs.length) return 'no-otp-inputs';
        if (inputs.length === 1) {
            inputs[0].value = code;
            inputs[0].dispatchEvent(new Event('input', { bubbles: true }));
            inputs[0].dispatchEvent(new KeyboardEvent('keyup', { bubbles: true }));
            return 'filled-single';
        }
        for (var i = 0; i < inputs.length && i < code.length; i++) {
            inputs[i].value = code[i];
            inputs[i].dispatchEvent(new Event('input', { bubbles: true }));
            inputs[i].dispatchEvent(new KeyboardEvent('keyup', { bubbles: true }));
        }
        return 'filled-split';
    })();
""".trimIndent()
        binding.webView.evaluateJavascript(js) { result ->
            Log.d("ShahinOtp", "autofill result: $result")
        }
    }

    private fun showLanguageDropdown(anchor: View) {
        val inflater = LayoutInflater.from(this)
        val popupView = inflater.inflate(R.layout.popup_language_menu, null) as LinearLayout

        val popupWindow = PopupWindow(
            popupView,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            true
        )

        val languages = listOf("FA" to "فارسی", "EN" to "English")

        languages.forEach { (shortName, name) ->
            val itemView = inflater.inflate(R.layout.row_language, popupView, false)
            val tvShortName =
                itemView.findViewById<TextView>(R.id.tv_language_short).apply { text = shortName }
            val tvLanguage = itemView.findViewById<TextView>(R.id.tv_language).apply { text = name }

            tvShortName.setOnClickListener {
                popupWindow.dismiss()
                val shortLangName = tvShortName.text.toString().lowercase()
                if (shortLangName == lang) return@setOnClickListener
                sharedPref.edit().putString(PREF_KEY_LANG, shortLangName).apply()
                applyAppLocale(shortLangName, animated = true)
                // Switch the site too — its routes are locale-prefixed; the old JS push
                // targeted a function the site never had.
                switchSiteLocale(shortLangName)
            }

            tvLanguage.setOnClickListener { tvShortName.performClick() }

            popupView.addView(itemView)
        }

        popupWindow.elevation = 10f
        popupWindow.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        popupWindow.showAsDropDown(anchor)
    }


    private fun getOtp(sms: String): String {
        // Prefer the origin-bound WebOTP line ("@host #12345") — digit runs can
        // also appear inside the app-hash line; fall back to the first 4-8 run.
        val webOtp = "#([0-9]{4,8})".toRegex().find(sms)?.groupValues?.get(1)
        if (webOtp != null) return webOtp
        return "[0-9]{4,8}".toRegex().find(sms)?.value ?: ""
    }

    /**
     * Opens [pkg]'s page in this build's own store (a store build must not point
     * at another store), trying the store app first and its website second.
     */
    private fun openAppDetails(pkg: String) {
        for ((uri, storePackage) in StorePolicy.appDetailsTargets(BuildConfig.STORE_CHANNEL, pkg)) {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uri))
            if (storePackage != null) intent.setPackage(storePackage)
            try {
                startActivity(intent)
                return
            } catch (_: ActivityNotFoundException) {
                // try the next target
            }
        }
    }

    /**
     * The site's JS bundle needs a modern Chromium (e.g. Array.prototype.at, Chromium 92+);
     * an outdated System WebView makes the site crash into its 500 page. Detect it up
     * front and point the user at the Play Store page of the ACTIVE WebView provider.
     */
    private fun promptWebViewUpdateIfOutdated() {
        val provider = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            WebView.getCurrentWebViewPackage()
        } else {
            try {
                packageManager.getPackageInfo("com.google.android.webview", 0)
            } catch (_: PackageManager.NameNotFoundException) {
                null
            }
        } ?: return
        val major = provider.versionName?.substringBefore('.')?.toIntOrNull() ?: return
        if (major >= MIN_WEBVIEW_MAJOR) return

        MaterialAlertDialogBuilder(this)
            .setTitle(getString(R.string.webview_outdated_title))
            .setMessage(getString(R.string.webview_outdated_desc))
            .setCancelable(true)
            .setPositiveButton(getString(R.string.webview_outdated_update)) { dialog, _ ->
                dialog.dismiss()
                openAppDetails(provider.packageName)
            }
            .setNegativeButton(getString(R.string.webview_outdated_later)) { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }
}
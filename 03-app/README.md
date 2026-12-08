# 03 — Shahin Android app

The app is a **native Android shell** (Kotlin, one `:app` module) around the Shahin PWA, plus a
home-screen widget. Almost all product UI is the web dashboard inside a WebView.

## What the app does

- **First-run intro** — three slides with skip/start.
- **Dashboard** — full-screen WebView of `https://my.shahin.live`. Login is the website's email or
  mobile OTP; the session lives in the WebView's app-private HttpOnly cookie store.
- **OTP autofill** — the source in this pack includes an SMS-Retriever path. A follow-up (merge
  request !2448) adds layered SMS User Consent / raw-SMS fallback and a retry when the OTP boxes
  mount. **Only claim zero-tap or automatic OTP fill if the shipped build contains that
  follow-up.**
- **Home-screen widget** — per-widget configuration (website, theme, language, background
  opacity). Shows the project title, real-time / today / yesterday page views, growth and a
  7-day histogram. Refreshes automatically; when the session expires it asks the user to open the
  app rather than rendering a blank widget.
- **Language and theme** — Persian/English, light/dark; the app follows the site's theme and
  locale and switches in place.
- **Error states** — no internet, outdated WebView.

## What the app does not do

- **No native session replay.** Session replay is a dashboard feature shown inside the WebView.
- **No notifications.** There is no notification permission or notification UI.
- **No in-app purchase.** Bazaar and Myket builds carry no billing SDK and sell nothing; the
  direct build sells plans on the website through Zibal.

## Identity

| Field | Value |
| --- | --- |
| Package (prod) | `live.shahin` |
| Package (dev) | `live.shahin.dev` |
| App name | `SHAHIN` / `شاهین` |
| Locales | `en`, `fa` (RTL) |
| min / target SDK | 24 / 36 |
| Variants | `dev`/`prod` × `direct`/`bazaar`/`myket` |
| PWA URL | `https://my.shahin.live` |

## Source map (`source/android/`)

| Path | What |
| --- | --- |
| `app/src/main/java/live/shahin/activity/MainActivity.kt` | WebView shell, JS bridge, theme/locale sync, OTP listener. |
| `app/src/main/java/live/shahin/activity/WidgetSettingActivity.kt` | Widget configuration and preview. |
| `app/src/main/java/live/shahin/MyWidgetProvider.kt`, `WidgetPrefs.kt`, `FetchDataWorker.kt` | Widget rendering and refresh. |
| `app/src/main/java/live/shahin/data/` | Retrofit/GraphQL widget data. |
| `app/src/main/java/live/shahin/store/StorePolicy.kt` | Store channel behavior (Bazaar/Myket sell nothing). |
| `app/src/main/res/values/strings.xml`, `values-fa/strings.xml` | Exact UI copy. |
| `app/src/main/res/layout/` | Intro, main, widget and settings layouts. |
| `app/src/main/res/drawable/`, `app/src/prod/res/mipmap-*` | Brand, widget and launcher assets. |
| `app/src/main/assets/` | Lottie launch/no-internet animations. |

## Licensing and omissions

- The AppMetrica client key in `Constants.kt` is replaced with `YOUR_APPMETRICA_API_KEY`.
- The licensed native fonts (Kalameh, Yekan) are removed; the source will not build as-is.
- Keystores, env files, CI config and build caches are excluded.
- This source is **reference context**, not a release artifact.

## What to show in the video

1. The app icon and first-run intro.
2. Login with a phone number / one-time code (real web login).
3. The dashboard on a phone: switch between Analytics, Performance and SEO.
4. The home-screen widget with live/today/yesterday numbers.
5. A language switch and a light/dark switch.

Keep real UI as real screenshots; do not let a generative model redraw Persian UI text.

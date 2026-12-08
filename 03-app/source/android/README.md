# Shahin Android — reference snapshot

This is the curated Android app source for the video-context pack. It is **not a buildable
release**: release signing, CI configuration, keystores and the licensed native fonts are omitted.

For the app's feature truth, identity and what to show in the video, read
[`03-app/README.md`](../../../README.md).

## What is here

- One `:app` module (Kotlin, XML views) wrapping the Shahin PWA in a WebView, plus a home-screen
  widget.
- Flavor dimensions: `mode` (`dev`/`prod`) × `store` (`direct`/`bazaar`/`myket`).
- Package `live.shahin` (prod) and `live.shahin.dev` (dev); PWA `https://my.shahin.live`.
- `app/src/main/java/live/shahin/` — WebView shell, JS bridge, widget, data layer, store policy.
- `app/src/main/res/` — layouts, strings (FA/EN), colors, themes, widget and brand drawables.
- `app/src/main/assets/` — Lottie launch/no-internet animations.
- `app/src/test/` — the existing unit test(s).

## What is removed

- Release signing and the keystore path.
- CI/CD configuration and build tooling.
- The AppMetrica client key (replaced with `YOUR_APPMETRICA_API_KEY`).
- The licensed native fonts (Kalameh, Yekan); the themes still reference them.
- Build output and local caches.

## Reading the source

- `app/src/main/res/values/strings.xml` and `values-fa/strings.xml` are the exact UI copy.
- `MainActivity.kt` is the WebView shell and JS bridge.
- `WidgetSettingActivity.kt`, `MyWidgetProvider.kt` and `WidgetPrefs.kt` are the widget.
- `store/StorePolicy.kt` explains why Bazaar/Myket builds sell nothing.

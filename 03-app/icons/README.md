# Icons and app visuals

## Launcher

`launcher/mipmap-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}/logo_launcher.png` — the production launcher
icon at every density. Use `xxxhdpi` for a 1080p composition.

## App logo / widget

- `ic_logo.png` — the in-app logo (100×80).
- `logo_widget.png` — the horizontal widget wordmark (200×40).
- `logo_widget_rotate_light.png` / `logo_widget_rotate_dark.png` — vertical widget wordmarks
  (40×200) for edge placements.
- `widget_prev.jpg` — the official widget preview (489×269): project title, 7-day histogram and
  real-time / yesterday / today counters. Use it for the widget shot.

## Lottie

- `lottie/anim_first.json` — the launch animation.
- `lottie/anim_no_internet.json` — the no-internet state.

Render Lottie frames with a Lottie player (or export a WebM/PNG sequence) and composite them; do
not let a video model redraw them.

## Brand marks

Use the official SVGs in `01-brand/logos/` for the wordmark/logomark. The launcher icon is a
raster; do not upscale it beyond its density.

# Screenshots and marketing visuals

All dashboard images come from the public Shahin website and use **synthetic data**. They are
safe for a public video; do not replace them with production captures that contain customer names,
domains or traffic.

## Dashboard sets (`*.webp`)

Naming: `<page>-<light|dark>-<fa|en>.webp`. Each set is its own subfolder. The `-mini` crops are
intentionally not included.

| Set | Pages |
| --- | --- |
| `dash-shots` | `pages`, `tags`, `referrer`, `utm` |
| `feature-shots` | `journey`, `replay`, `patterns`, `kiosk` |
| `perf-shots` | `cwv`, `infra`, `render` |
| `seo-shots` | `lifecycle`, `queue`, `structure` |
| `sr-shots` | `player`, `list`, `info` (session replay UI) |

Every set has light/dark and Persian/English variants. Prefer the FA variants for the Persian cut
and the dark variants for a premium hero or an end card.

## Marketing SVGs (`marketing/`)

- `shahin-panel.svg` / `shahin-panel-dark.svg` — the clean dashboard hero illustration.
- `analytics-hero.svg`, `analytics-preview.svg`, `analytics-audience.svg`,
  `analytics-engagement.svg`, `analytics-kiosk.svg`, `analytics-tab.svg` — service illustrations.
- `full-logo-en.svg`, `full-logo-en-dark.svg`, `logo-fa.svg`, `logo-full-fa.svg`,
  `logo-full-fa-dark.svg`, `pattern.svg` — brand marks and the public-site pattern.

## App visuals (`app/`)

- `sticker_intro_1.png`, `sticker_intro_2.png`, `sticker_intro_3.png` — the intro-slide
  illustrations (phone with a rising chart, etc.).

## How to use them

1. Composite the real screenshots into a phone/tablet mockup; do not generate UI text.
2. For the widget shot, use `../icons/widget_prev.jpg` and the launcher icon; place them on a
   branded home-screen background.
3. Keep the UI at a readable scale: one dashboard per 2–3 seconds, zoom only into the KPI row or a
   chart, never into small table text.
4. Add the brand pattern at low opacity as a background; keep the logo on a solid area.

## Do not use

- `somemotion/guide/images/**` — production screenshots with real customer data.
- Any client logos or competitor logos (not included).

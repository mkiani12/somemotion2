# Shot list — exact assets

Use real screenshots for every UI frame. AI generation is only for backgrounds, device mockups,
abstract motion and (optionally) the mascot.

| # | Shot | Duration | Assets | Text | Transition |
| --- | --- | --- | --- | --- | --- |
| 1 | Dark hero, slow push-in | 3.0 s | `03-app/screenshots/dash-shots/pages-dark-fa.webp`; `01-brand/logos/design-system/logo-fa-light.svg` (white/dark variant) | «پلتفرم شما / بدون نقطه کور.» | Fade in from black; orange light sweep |
| 2 | Fragmented data montage → calm | 4.0 s | Two real UI fragments from `dash-shots/pages-light-fa.webp` and `seo-shots/queue-light-fa.webp`, blurred/desaturated | «داده زیاد است؛ تصمیم سخت.» | 3-frame staccato then hard cut |
| 3 | Phone reveal → login | 4.0 s | Phone mockup (AI or design); real web login capture; launcher `03-app/icons/launcher/mipmap-xxxhdpi/logo_launcher.png` | «ورود ساده، با شماره موبایل.» | Phone rises, 280 ms decelerate |
| 4 | Home screen widget | 7.0 s | `03-app/icons/widget_prev.jpg` (reference); rebuild at high res; widget logo `03-app/icons/logo_widget.png`; launcher icon | «آمار زنده، روی صفحه اصلی.» | Match cut to home screen; numbers tick |
| 5 | Dashboard beats | 9.0 s | `dash-shots/pages-light-fa.webp` → `perf-shots/cwv-light-fa.webp` → `seo-shots/queue-light-fa.webp` → `feature-shots/replay-light-fa.webp` | «آنالیتیکس، سرعت و سئو؛ یک مرجع واحد.» | 200 ms crossfades; slow push-ins |
| 6 | End card | 8.0 s | `01-brand/logos/design-system/logo-fa-dark.svg`; brand pattern at 8–12% opacity; orange brand line | «بدون نقطه کور.» + «از کافه‌بازار نصب کنید.» | Slow fade; logo settles |

## Optional insert shots

- **Language/theme switch**: a 1.5 s beat on the dashboard switching FA→EN or light→dark; use
  `pages-light-fa.webp` → `pages-dark-en.webp`. Add only if the cut runs 35 s.
- **Mascot**: a soft-3D Shahin character in the end card or the intro; follow
  `01-brand/product-personality.md` §7. Do not place it in data contexts.
- **App icon on the home screen**: a clean home-screen mockup with the launcher icon and the
  widget; no fake app names around it.

## Asset rules

- Light/dark and FA/EN variants exist for every dashboard; pick the variant that matches the
  surrounding frame.
- Keep one idea per shot; do not show a full dashboard with unreadable table text.
- Real UI text must stay crisp; export screenshots at 2× the final pixel size before scaling.
- Do not use `somemotion/guide/images/**` (real customer data) or any client logo.

# Shot list — exact assets

**Hybrid workflow:** record the real app on a demo/internal project for shots 2–5; use AI only for
backgrounds, the phone mockup, transitions and the CTA overlay. Never generate Persian UI text.

## The recording first

Before generating anything, record the five-step scenario on a **demo or internal project**:

1. App opens on the post-sign-in dashboard.
2. Tap the menu; the side drawer opens; scroll slowly so every group is visible.
3. Open «تنظیمات ویجت».
4. Set website, theme (system/light/dark), language (system/FA/EN), background transparency, one
   by one.
5. Add the widget to the home screen; close the app; end on the home screen with the widget.

**Do not use the PM's reference recording**: it contains real customer domains and a phone number.
No real customer domain, traffic number or phone number may appear in the final video.

## Shot table

| # | Time | Shot | Assets | Text |
| --- | --- | --- | --- | --- |
| 1 | 0.0–3.0 | Headline card | `03-app/icons/launcher/mipmap-xxxhdpi/logo_launcher.png`; `01-brand/logos/design-system/logo-fa-dark.svg`; brand pattern at 8–12% | «اپلیکیشن اندروید شاهین منتشر شد» |
| 2 | 3.0–7.0 | App opens after sign-in | Screen recording (demo project); fallback dashboard frame `03-app/screenshots/dash-shots/pages-light-fa.webp` | «همان حساب کاربری، همه سرویس‌ها» |
| 3 | 7.0–12.0 | Drawer opens (rail + panel) | Screen recording of the hamburger drawer; the rail shows Analytics, Performance, SEO, Projects, Support (Billing hidden in store builds); the panel shows the active module's items. Switch modules; do not invent items. See `03-app/app-shell-and-menu.md`. | «تمام پنل، در جیب شما» |
| 4 | 12.0–18.0 | Widget settings | Screen recording of «تنظیمات ویجت»; labels: وب‌سایت، پوسته، زبان، میزان شفافیت پس‌زمینه. | «وب‌سایت · پوسته · زبان · شفافیت» |
| 5 | 18.0–24.0 | Add widget / home screen | Screen recording of the add action and the home screen; `03-app/icons/widget_prev.jpg` as the visual reference; `03-app/icons/logo_widget.png`. | «آمار لحظه‌ای روی صفحه اصلی» |
| 6 | 24.0–30.0 | Home screen + CTA | The same home-screen frame; CTA overlay; `01-brand/logos/design-system/logo-fa-dark.svg` small in a corner; Bazaar URL. | «دریافت از کافه‌بازار» + `cafebazaar.ir/app/live.shahin` |

## Asset notes

- The app icon is a raster; use the `xxxhdpi` version at 1080p.
- The side menu and widget settings are **not** in the repo screenshots; they must be recorded from
  the real app. The dashboard screenshots are fallbacks for the background, not a substitute for
  the five steps.
- The widget preview is a reference; rebuild the widget at high resolution or use a real
  recording of the home screen.
- Keep the UI at a readable scale: one setting per 1.5 s in shot 4; do not zoom into unreadable
  table text.
- The Bazaar build hides billing; do not show a billing entry in the menu.

## Do not use

- The PM's reference recording (customer data).
- `somemotion/guide/images/**` (real customer data).
- Client logos, competitor logos, AI-tool logos.
- Any demo-only box that is not in the real product or the screenshots.

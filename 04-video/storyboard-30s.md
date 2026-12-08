# Storyboard — 30–35 s master (16:9)

Six shots. Times are cumulative. Persian is the primary on-screen language; English is the
subtitle/secondary cut.

| # | Time | Visual | On-screen text (FA / EN) | Voiceover (FA) |
| --- | --- | --- | --- | --- |
| 1 | 0.0–3.0 | Dark hero. A slow push-in on a dim dashboard; a soft orange glow sweeps across the KPI row. The wordmark fades in bottom-right. | «پلتفرم شما، بدون نقطه کور.» / “Your platform, no blind spots.” | «پلتفرم شما، بدون نقطه کور.» |
| 2 | 3.0–7.0 | Fast, fragmented montage of scattered numbers/tabs (real UI, slightly blurred and desaturated), then a hard cut to calm. | «داده زیاد است؛ تصمیم سخت.» / “Too much data. Hard decisions.” | «وقتی داده‌ها پراکنده‌اند، تصمیم‌گیری سخت می‌شود.» |
| 3 | 7.0–11.0 | Phone mockup enters from the bottom. Launcher icon → app opens → the real login screen; a phone number and a one-time code are typed. | «ورود ساده، با شماره موبایل.» / “Simple sign-in with your phone.” | «شاهین را همراه داشته باشید؛ ورود ساده، با شماره موبایل.» |
| 4 | 11.0–18.0 | Cut to the home screen. The Shahin widget sits under the clock; the realtime/today/yesterday numbers tick up and the 7-day bars fill. | «آمار زنده، روی صفحه اصلی.» / “Live stats on your home screen.” | «آمار لحظه‌ای، امروز و دیروز، روی صفحه اصلی گوشی شما.» |
| 5 | 18.0–27.0 | Phone again. Three 2–3 s beats: Pages dashboard → Performance (Core Web Vitals) → SEO Action Queue; end on the Session Replay UI (dashboard feature). | «آنالیتیکس، سرعت و سئو؛ یک مرجع واحد.» / “Analytics, performance and SEO. One source of truth.” | «آنالیتیکس، سرعت و سئو؛ همه در یک مرجع واحد.» |
| 6 | 27.0–35.0 | End card: dark neutral, official logo, the promise, the Bazaar CTA. The orange brand line draws underneath. | «با شاهین، پلتفرم شما نقطه کوری نخواهد داشت.» + «از کافه‌بازار نصب کنید» / “Get it on Cafe Bazaar.” | «با شاهین، پلتفرم شما نقطه کوری نخواهد داشت. همین حالا از کافه‌بازار نصب کنید.» |

## Shot notes

1. **Hook.** Use a dark dashboard screenshot (`pages-dark-fa.webp`) at low brightness, not a
   generated UI. The orange glow is a post effect.
2. **Problem.** Do not clutter with fake charts. Use two real UI fragments, blurred, plus a neutral
   “noise” texture; the contrast is the point.
3. **Login.** The app has no native login; show the real web login inside the phone mockup. The
   phone/OTP screen is the website's. Do not animate a fake native keyboard.
4. **Widget.** Use `03-app/icons/widget_prev.jpg` as the reference; rebuild the widget at high
   resolution from the layout or use the preview. The numbers may tick, but keep them synthetic.
5. **Dashboard.** Use `dash-shots/pages-light-fa.webp`, `perf-shots/cwv-light-fa.webp`,
   `seo-shots/queue-light-fa.webp`, `feature-shots/replay-light-fa.webp`. One idea per beat.
6. **End card.** Logo from `01-brand/logos/design-system/logo-fa-light.svg` on `#191919` (use the
   white/dark variant) or `logo-fa-dark.svg` on a light card. The CTA is text, not a third-party
   store badge unless the owner supplies the official badge.

## Transitions

- 1→2: soft crossfade (200 ms) into a quick 3-frame staccato, then a calm cut.
- 2→3: hard cut on the beat; phone rises with a 280 ms decelerate.
- 3→4: match cut from the phone screen to the home screen; widget numbers animate.
- 4→5: slide up into the phone; dashboard beats are 200 ms crossfades.
- 5→6: slow fade to the end card; logo settles; CTA fades in.

## Music

A minimal, warm electronic bed at ~90–100 BPM; one soft impact on the app reveal and one on the
end card. No vocals. Keep the mix under the VO (-14 LUFS integrated, VO -16 to -14 LUFS).

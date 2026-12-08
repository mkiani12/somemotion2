# Ready-to-use prompt — Shahin Android launch (30 s)

Use this as the production brief for an AI-assisted motion video builder. It is written so a
text-to-video tool, an image-to-video tool, or a human motion designer using AI can follow it.

> **The UI must be real.** The five-step app flow cannot be generated: record it on a demo/internal
> project first. AI is for the headline card, phone lighting, transitions, the widget landing and
> the CTA overlay. Never let a model draw Persian UI text, a menu, a dashboard or a logo.

---

## Master prompt (copy)

> You are a senior motion designer producing a **30-second launch video** for **Shahin**, a
> Persian-first web-analytics platform, for **Cafe Bazaar** and Telegram. The story is the app
> itself: the full Shahin panel on your phone, with the home-screen widget as one feature.
>
> **Deliverables**
> - 1920×1080, 16:9, 30 fps, exactly **30.0 seconds** (hard cap; the internal issue allows at most
>   30 s). An optional extended cut may run to **40 s**, but it is not the Bazaar cut.
> - A **full Persian version** (Persian VO + Persian on-screen text) and a **full English version**
>   (English VO + English text). Not a subtitle-only variant.
> - 9:16 (1080×1920) and 1:1 (1080×1080) re-frames for other screens.
> - Subtle, serious music bed under the VO; no vocals; no copyrighted track.
>
> **Five-step scenario (must follow in this exact order)**
> 1. Open the Shahin app; start on the screen it opens after sign-in.
> 2. Open the side menu; every service and dashboard is visible.
> 3. Go to the widget settings («تنظیمات ویجت»).
> 4. Set each setting, one by one: website (وب‌سایت), theme (پوسته: system/light/dark), language
>    (زبان: system/Farsi/English), background transparency (میزان شفافیت پس‌زمینه).
> 5. Add the widget to the phone home screen; end on the home screen with the widget.
>
> **Look and feel**
> - Use the real Shahin palette: brand primary **#FF5C2F**; light `#FFFFFF`/`#FAFAFA`/`#F5F5F5`;
>   dark `#191919`/`#202020`/`#3A3A3A`; text `#191919`/`#4D4D4D`/`#7C7C7C`; borders
>   `#EEEEEE`/`#E0E0E0`; state success `#4CAF50`, error `#FF6666`, warning `#D56A32`, info
>   `#5CADF9`.
> - Persian type **IRANSansX**, Latin **Roboto**; headings 500, body 400, display numbers 600.
>   Persian letter-spacing 0; RTL.
> - Premium, calm, modern; **restrained hype**. Slow push-ins, soft crossfades, gentle parallax.
>   No rapid cuts, no glitch, no lens flares, no 3D logo distortion.
> - Match the approved Telegram card: headline **«اپلیکیشن اندروید شاهین منتشر شد»** and CTA
>   **«دریافت از کافه‌بازار»**.
>
> **Story beats and timing (30.0 s)**
> 1. 0–3 s — Headline card: app icon + «اپلیکیشن اندروید شاهین منتشر شد»; a soft orange sweep.
> 2. 3–7 s — App opens on the post-sign-in dashboard; the same account is visible; text «همان
>    حساب کاربری، همه سرویس‌ها».
> 3. 7–12 s — The hamburger opens the rail + panel drawer; the rail shows Analytics, Performance,
>    SEO, Projects, Support (Billing is hidden in store builds); switch modules and scroll the
>    panel items; text «تمام پنل، در جیب شما». See `03-app/app-shell-and-menu.md`.
> 4. 12–18 s — Widget settings: website → theme → language → transparency, one beat each; text
>    «وب‌سایت · پوسته · زبان · شفافیت».
> 5. 18–24 s — Add the widget; it lands on the home screen; the app closes; live/today/yesterday
>    numbers tick; text «آمار لحظه‌ای روی صفحه اصلی».
> 6. 24–30 s — Stay on the home screen with the widget; CTA overlay «دریافت از کافه‌بازار» +
>    `cafebazaar.ir/app/live.shahin`; logo small in a corner.
>
> **Persian VO**
> 1. «اپلیکیشن اندروید شاهین منتشر شد.»
> 2. «با همان حساب کاربری، به همه سرویس‌ها دسترسی دارید.»
> 3. «تمام داشبوردهای پنل، روی گوشی شما.»
> 4. «ویجت را با وب‌سایت، پوسته، زبان و شفافیت دلخواه تنظیم کنید.»
> 5. «آمار لحظه‌ای سایت را از صفحه اصلی گوشی ببینید؛ حتی بدون باز کردن اپلیکیشن.»
> 6. «همین حالا از کافه‌بازار دریافت کنید. شاهین؛ تکیه‌گاه استراتژیک شما در فراز و فرود داده‌ها.»
>
> **English VO**
> 1. The Shahin Android app is here.
> 2. Sign in with the same account and reach every service.
> 3. Every dashboard in the panel, on your phone.
> 4. Set the widget's website, theme, language and transparency.
> 5. See live site stats on your home screen — even without opening the app.
> 6. Get it on Cafe Bazaar. Shahin: your strategic anchor through the ups and downs of data.
>
> **Hard rules**
> - Use only features that exist in the real app/screenshots. Do not include demo-only boxes.
> - No real customer domain, traffic number, phone number or personal data. Record on a demo
>   project.
> - No in-app purchase, price, checkout or store-billing flow. The Bazaar build sells nothing.
> - No native session replay, notifications or other feature the app does not have.
> - No competitor names or logos; no client logos; no AI-tool logos.
> - Never generate Persian UI text; composite the real recording and set text in post.
> - The final file must be approved by the PM before publishing (issue 868 DoD).
>
> **Motion reference**
> Study the pacing and polish of `https://github.com/mexicat/pdoom-video` as a quality reference
> (energy, typography, transitions), but keep Shahin's calm, serious business tone. Do not copy
> its content, colors or branding.
>
> **Music**
> A minimal, warm, modern bed at ~90–100 BPM, low under the VO; one soft impact on the headline and
> one on the widget reveal; a warm resolve on the CTA. Serious, no vocals, no jingle.

---

## Caption alignment

The approved caption that will sit below the video is in `pm-caption.md`. The video must match its
five claims, in this order:

1. The Shahin Android app is here.
2. Every service and dashboard, with the same account, on the phone.
3. No desk needed — anytime, anywhere.
4. The widget shows live stats even without opening the app.
5. Get it on Cafe Bazaar; then the sign-off and `@shahin_analytics`.

Do not add a claim the caption does not make, and do not omit one it does.

## Per-shot generation prompts (graphics only)

1. **Headline card background.** Deep neutral studio space (`#191919` → `#202020`), a soft orange
   (#FF5C2F) glow sweeping from the right, a faint rounded-card grid out of focus. Slow push-in.
   No text, no UI, no logo.
2. **Phone-stage background.** Premium dark surface with a soft gradient and a gentle rim light;
   empty phone mockup rising from the bottom. Screen is empty (the real recording is composited).
   No UI, no text.
3. **Menu transition.** A translucent dark panel sliding over the dashboard with a 200 ms
   crossfade; soft shadow; no text.
4. **Settings beats.** Four clean close-up surfaces with soft depth of field, each ready for a real
   settings screenshot; subtle parallax. No text.
5. **Widget landing.** A soft 3D phone home-screen surface; a rounded widget slot appears with a
   gentle scale/opacity settle; small orange accent. No icons, no text.
6. **CTA background.** Dark-to-warm gradient with the brand pattern at 8–12% opacity; a thin orange
   line draws in; empty space for the CTA text. No text, no logo.

## Negative prompt

> text, Persian/Arabic script, UI, dashboard, menu, settings, charts, numbers, logos, icons,
> watermarks, people, hands, faces, stock photography, lens flare, glitch, fast cuts, strobe,
> neon, cyberpunk, 3D artifacts, distorted geometry, extra fingers, low resolution, compression
> artifacts, competitor brands, price tags, shopping carts, buy buttons.

## Workflow

1. Record the five steps on a demo/internal project; export at 2× the final resolution.
2. Generate only the backgrounds/mockups above; pick the best take per shot.
3. Composite the real recording into the phone frames; add the logo, text, VO and captions in
   post. Do not let the model redraw the UI.
4. Grade to the palette; protect `#FF5C2F`.
5. Export the 16:9 master, 9:16 and 1:1 re-frames; the FA and EN versions.
6. QA against `specs.md` and the issue-868 DoD; send to the PM for review.

## Not this video

The prompt you may have seen for the **Video Analytics dashboard** video (1:30+, “video events are
auto-captured, no manual setup”) is a different brief. It lives in `prompt-video-dashboard.md`.
Do not put the auto-capture claim into the 30-second app video: it is not part of the app launch
scenario and would confuse the viewer.

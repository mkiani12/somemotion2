# Issue 868 — the scenario (source of truth)

Internal tracking issue: **“[Feature] Android app launch: short promo video (max 30 s)”**
(sprint 44, assignee m.kiani). The issue is the authority for the video's content and length.

## Summary

The Shahin Android app is live on Cafe Bazaar: **<https://cafebazaar.ir/app/live.shahin>**. The
team needs a short launch video for Telegram and social media. The story is **the app itself** —
the full Shahin panel on your phone — and the widget is one of its features.

**Maximum length: 30 seconds.**

## Scenario (must follow in this order)

1. **Open the Shahin app.** Start on the screen the app opens after sign-in.
2. **Open the menu.** Open the side menu so every service and dashboard is visible. The viewer
   must see that the full panel is in the app.
3. **Go to the widget settings** («تنظیمات ویجت»).
4. **Set each widget setting, one by one:**
   - **وب‌سایت** — website
   - **پوسته** — theme: پیش‌فرض سیستم / روشن / تاریک
   - **زبان** — language: پیش‌فرض سیستم / فارسی / English
   - **میزان شفافیت پس‌زمینه** — background transparency
5. **Add the widget to the phone's home screen.** End on the home screen with the Shahin widget
   in place.

## Notes from the issue

- **No real customer data.** Record on a demo or internal project. No real customer domain or
  phone number may appear. The PM's reference recording shows real customer domains and a phone
  number, so it cannot be reused as-is.
- Keep the visual style consistent with the approved Telegram post image (social-card gallery
  `wireframes/release-notes-social/samples.html`, card «اپلیکیشن اندروید شاهین»): headline
  **«اپلیکیشن اندروید شاهین منتشر شد»** and **«دریافت از کافه‌بازار»**.
- On-screen text is Persian, in the formal brand voice («شما»).

## Definition of Done

- [ ] The video follows the five steps above, in order.
- [ ] It is at most 30 seconds long.
- [ ] No real customer domain, number or phone number is visible.
- [ ] The final file is shared with the PM for review before publishing.

## How this pack follows it

- The 30 s storyboard (`storyboard-30s.md`) is built on the five steps in order.
- The live menu is the unified **rail + panel** sidebar; the module/item tree is in
  `03-app/app-shell-and-menu.md`, and the approved design mocks are in `03-app/menu-redesign/`.
- The PM caption (`pm-caption.md`) is the text that will sit below the video; its claims match the
  same five steps.
- The AI prompt (`ai-generation-prompt.md`) requires a real screen recording of the five steps on
  a demo project; AI is used only for motion/graphics, never for the app UI.
- The Bazaar URL and Telegram handle are in `bazaar-listing.md` and `pm-caption.md`.

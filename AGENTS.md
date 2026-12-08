# AGENTS.md — instructions for the AI video agent

You are producing a **short product video for the Shahin Android app** and the **Cafe Bazaar
listing**. This repository is your only context. Read the files below before generating anything.

## Mission

Make a clean, credible **30-second** launch video for the Shahin Android app on **Cafe Bazaar** and
Telegram. The story is the app itself — the full Shahin panel on the phone — with the home-screen
widget as one feature. Follow the five-step scenario in `04-video/issue-868-scenario.md` in order,
and match the approved caption in `04-video/pm-caption.md`.

The Bazaar page is **<https://cafebazaar.ir/app/live.shahin>**; the video is published as an
**Aparat link** on that page. Telegram: `@shahin_analytics`.

## Non-negotiable rules

1. **Use only facts in this repository.** Do not invent features, numbers, customers, awards or
   integrations. If a claim is not in `02-product/` or `03-app/`, do not make it.
2. **No fabricated metrics.** Dashboard screenshots contain synthetic data. Do not present a
   number as a real customer's result.
3. **No in-app purchase.** Bazaar and Myket builds sell nothing; the app is a login-required
   companion. Purchases happen on the website only in the direct build. Never show a Bazaar
   "buy" flow, price, or store checkout.
4. **Full Persian and full English versions.** Produce a Persian master (Persian VO + text) and a
   separate English master (English VO + text), not a subtitle-only variant. Persian is RTL.
   Follow `01-brand/ux-writing.md` and the named audience messages in
   `02-product/audiences.md`.
5. **30 seconds, five steps.** The issue-868/Bazaar cut is **30.0 s hard cap** and follows the five
   steps in order: app opens after sign-in → menu with all services → widget settings (website,
   theme, language, transparency) → add widget → end on the home screen. An optional extended cut
   may run to 40 s; it is not the Bazaar cut.
6. **Record the UI; generate only the motion.** The five steps are real app UI. Record them on a
   demo/internal project; use AI for backgrounds, phone mockups, transitions and the CTA overlay.
   Never generate Persian UI text. No real customer domain, number or phone number.
7. **Only real features.** Do not include demo-only boxes or features the app does not have
   (native session replay, notifications, in-app purchase).
8. **Brand palette.** Use the canonical UI palette in `01-brand/palette.md`. Brand primary is
   **`#FF5C2F`**. The older `#F2572D` in the mascot guide is not the UI primary.
9. **Typography.** Persian: IRANSansX; Latin: Roboto. The licensed Persian binaries are not in
   this repo. Use them only if the owner supplies them locally; otherwise render Persian text
   with a licensed substitute and flag it. Never use Kalameh/Yekan for marketing; they are
   Android-native UI fonts only.
10. **Logo.** Use the provided SVG variants under `01-brand/logos/`. Do not redraw, recolor,
   stretch, crop or add effects. Keep clear space. Never place the logo on a busy pattern.
11. **Tone.** Calm, precise, confident. No hype, no exclamation-mark spam, no emoji in data
   contexts. Follow the four writing laws: decisiveness, brevity, intellectual warmth, clarity.
12. **Motion.** "Calm & quick": short, purposeful transitions; no flashy 3D, no lens flares, no
   rapid cuts. See `01-brand/motion.md`.
13. **No customer data, no third-party logos, no competitor comparisons.** Do not use the
    customer-bearing screenshots or the client-logo files; they are not in this repo.
14. **AI-generated UI text is forbidden.** Video models cannot render Persian UI reliably. Use
    the real screenshots and add all text in post-production.
15. **No licensed fonts or third-party trademarks** may be embedded in the delivered repo or
    uploaded with the video.

## How to work

1. Read `04-video/issue-868-scenario.md`, `pm-caption.md`, `creative-brief.md`,
   `storyboard-30s.md`, `script-fa.md`, `script-en.md` and `specs.md`.
2. Pick assets from `03-app/screenshots/`, `03-app/icons/` and `01-brand/logos/`.
3. Generate only the backgrounds, device mockups, abstract motion and mascot shots with AI; keep
   real UI as real screenshots.
4. Compose the video, add Persian voiceover and captions, and export to the specs.
5. Validate against the checklist in `04-video/specs.md` and `04-video/bazaar-listing.md`.
6. If a required fact or asset is missing, stop and ask the owner; do not fill the gap with a
   plausible invention.

## File map

| Path | Use it for |
| --- | --- |
| `01-brand/brand-book.md` | Essence, promise, story, audiences, voice. |
| `01-brand/product-personality.md` | Mascot look, poses, sample dialogue. |
| `01-brand/ux-writing.md` | On-screen copy rules, tone by state, bilingual rules. |
| `01-brand/palette.md` | Exact colors and usage. |
| `01-brand/typography.md` | Fonts, scale, RTL rules. |
| `01-brand/motion.md` | Motion personality, durations, easing, mascot style. |
| `01-brand/logos/` | Official wordmarks and logomarks (SVG). |
| `01-brand/patterns/` | Brand patterns (SVG/PNG). |
| `01-brand/mascot/` | Mascot reference art. |
| `01-brand/tokens/` | CSS tokens and the data-viz spec. |
| `02-product/what-is-shahin.md` | The canonical description and value props. |
| `02-product/services.md` | Analytics, Performance, SEO, Events, Identity, Integrations, Billing. |
| `02-product/audiences.md` | The three buying-committee messages (verbatim FA + EN). |
| `02-product/pricing-and-plans.md` | Public plans and limits. |
| `02-product/testimonials.md` | Public testimonials with a consent warning. |
| `02-product/faq.md` | Public FAQ and onboarding steps. |
| `02-product/privacy-and-security.md` | Public privacy/security claims and the no-in-app-purchase rule. |
| `03-app/README.md` | What the app is and is not; feature truth. |
| `03-app/app-shell-and-menu.md` | The live rail+panel menu: modules, items, FA/EN labels, routes, flags. |
| `03-app/menu-redesign/` | Approved menu mocks (variant B drawer, responsive base, spec). |
| `03-app/ui-copy/` | Exact FA/EN onboarding, widget and error strings. |
| `03-app/screenshots/` | Synthetic dashboard/marketing visuals (light/dark, FA/EN). |
| `03-app/icons/` | Launcher icon, widget logo/preview, Lottie. |
| `03-app/source/android/` | App source (reference only; fonts and key removed). |
| `04-video/issue-868-scenario.md` | The authoritative five-step scenario and 30-second DoD. |
| `04-video/pm-caption.md` | The approved text below the video and its scene mapping. |
| `04-video/` | Brief, storyboards, FA/EN scripts, shot list, ready AI prompt, specs, Bazaar guide. |
| `04-video/prompt-video-dashboard.md` | Separate brief for the Video Analytics dashboard video (1:30+); not this video. |
| `05-references/` | Provenance and source URLs. |

## Deliverables

- **Issue-868 / Bazaar cut:** 1920×1080, 16:9, 30 fps, H.264/AAC, MP4, **30.0 s hard cap**.
- **Full Persian master:** Persian VO + Persian on-screen text.
- **Full English master:** English VO + English on-screen text (separate localization).
- **Optional extended cut:** 16:9, **≤40 s**; not the Bazaar cut.
- **Other screens:** 1080×1920 (9:16) and 1080×1080 (1:1) re-frames.
- Poster/thumbnail: **1280×720**.
- The Bazaar cut is hosted on **Aparat**; the Bazaar Media tab takes the Aparat link.
- Final file approved by the PM before publishing (issue 868 DoD).

## Final self-check

- [ ] The five issue-868 steps appear in order; the final frame is the home screen with the widget.
- [ ] The issue cut is **≤30.0 s**; the optional extended cut is ≤40 s.
- [ ] Full Persian and full English versions exist (VO + text).
- [ ] The video matches the PM caption (`04-video/pm-caption.md`).
- [ ] The real app was recorded on a demo project; no real customer data.
- [ ] Every claim is traceable to `02-product/` or `03-app/`.
- [ ] Brand primary is `#FF5C2F`; logo is an official SVG variant.
- [ ] No client logos, competitor names, demo-only boxes or fabricated numbers.
- [ ] No in-app purchase, native session replay or notifications.
- [ ] Persian text is RTL, correctly shaped, and not generated by the video model.
- [ ] File matches `04-video/specs.md`; Aparat + Bazaar steps are in `04-video/bazaar-listing.md`.
- [ ] PM review completed before publishing.

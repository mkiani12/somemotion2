# AGENTS.md — instructions for the AI video agent

You are producing a **short product video for the Shahin Android app** and the **Cafe Bazaar
listing**. This repository is your only context. Read the files below before generating anything.

## Mission

Make a clean, credible 30–45 second video that explains what Shahin is, shows the app and its
home-screen widget, and drives a Cafe Bazaar install. The owner will publish the video as an
**Aparat link** on the app's Bazaar page.

## Non-negotiable rules

1. **Use only facts in this repository.** Do not invent features, numbers, customers, awards or
   integrations. If a claim is not in `02-product/` or `03-app/`, do not make it.
2. **No fabricated metrics.** Dashboard screenshots contain synthetic data. Do not present a
   number as a real customer's result.
3. **No in-app purchase.** Bazaar and Myket builds sell nothing; the app is a login-required
   companion. Purchases happen on the website only in the direct build. Never show a Bazaar
   "buy" flow, price, or store checkout.
4. **Persian-first, bilingual.** Primary language is Persian (RTL); English is optional
   subtitles or a secondary cut. Follow `01-brand/ux-writing.md` and the named audience
   messages in `02-product/audiences.md`.
5. **Brand palette.** Use the canonical UI palette in `01-brand/palette.md`. Brand primary is
   **`#FF5C2F`**. The older `#F2572D` in the mascot guide is not the UI primary.
6. **Typography.** Persian: IRANSansX; Latin: Roboto. The licensed Persian binaries are not in
   this repo. Use them only if the owner supplies them locally; otherwise render Persian text
   with a licensed substitute and flag it. Never use Kalameh/Yekan for marketing; they are
   Android-native UI fonts only.
7. **Logo.** Use the provided SVG variants under `01-brand/logos/`. Do not redraw, recolor,
   stretch, crop or add effects. Keep clear space. Never place the logo on a busy pattern.
8. **Tone.** Calm, precise, confident. No hype, no exclamation-mark spam, no emoji in data
   contexts. Follow the four writing laws: decisiveness, brevity, intellectual warmth, clarity.
9. **Motion.** "Calm & quick": short, purposeful transitions; no flashy 3D, no lens flares, no
   rapid cuts. See `01-brand/motion.md`.
10. **No customer data, no third-party logos, no competitor comparisons.** Do not use the
    customer-bearing screenshots or the client-logo files; they are not in this repo.
11. **AI-generated UI text is forbidden.** Video models cannot render Persian UI reliably. Use
    the real screenshots and add all text in post-production.
12. **No licensed fonts or third-party trademarks** may be embedded in the delivered repo or
    uploaded with the video.

## How to work

1. Read `04-video/creative-brief.md`, `storyboard-30s.md`, `script-fa.md` and `specs.md`.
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
| `03-app/ui-copy/` | Exact FA/EN onboarding, widget and error strings. |
| `03-app/screenshots/` | Synthetic dashboard/marketing visuals (light/dark, FA/EN). |
| `03-app/icons/` | Launcher icon, widget logo/preview, Lottie. |
| `03-app/source/android/` | App source (reference only; fonts and key removed). |
| `04-video/` | Brief, storyboards, scripts, shot list, AI prompt, specs, Bazaar guide. |
| `05-references/` | Provenance and source URLs. |

## Deliverables

- Master: **1920×1080, 16:9, 30 fps, H.264/AAC, MP4, 30–45 s**.
- Bazaar cut: the same file, hosted on Aparat; the Bazaar panel takes the Aparat link.
- Optional vertical: **1080×1920, 9:16, 15 s** for social.
- Poster/thumbnail: **1280×720**.
- Persian voiceover + burned-in or sidecar Persian captions; optional English subtitles.

## Final self-check

- [ ] Every claim is traceable to `02-product/` or `03-app/`.
- [ ] Brand primary is `#FF5C2F`; logo is an official SVG variant.
- [ ] No customer data, client logos, competitor names or fabricated numbers.
- [ ] No in-app purchase implication.
- [ ] Persian text is RTL, correctly shaped, and not generated by the video model.
- [ ] File matches `04-video/specs.md`; Aparat + Bazaar steps are in `04-video/bazaar-listing.md`.

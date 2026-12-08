# Shahin — AI Video Context Pack

A self-contained context repository for AI agents producing:

- the **Shahin Android app release video**, and
- the **Cafe Bazaar listing media and copy**.

It collects the brand, product, UI, app and marketplace facts an AI needs in one place. It is
**context, not a buildable product**. Secrets, customer data, internal planning documents and
licensed font binaries are deliberately excluded.

> **Proprietary.** Published as reference context for AI assistants only. No license is granted
> to reuse, redistribute or create derivative works from the source code, brand assets or
> documents. See [`NOTICE.md`](./NOTICE.md).

## Start here

1. [`AGENTS.md`](./AGENTS.md) — the rules an AI agent must follow (read first).
2. [`04-video/creative-brief.md`](./04-video/creative-brief.md) — goal, audience, message,
   deliverables.
3. [`04-video/storyboard-30s.md`](./04-video/storyboard-30s.md) and
   [`04-video/script-fa.md`](./04-video/script-fa.md) — the shot-by-shot plan and Persian voiceover.
4. [`04-video/ai-generation-prompt.md`](./04-video/ai-generation-prompt.md) — a ready prompt for
   an AI video tool.
5. [`04-video/bazaar-listing.md`](./04-video/bazaar-listing.md) — Bazaar media requirements,
   Aparat workflow and listing copy.

## What is inside

| Folder | Contents |
| --- | --- |
| `01-brand/` | Brand book, personality, UX-writing guide, exact palette, typography, motion, logos, patterns, mascot art, design tokens. |
| `02-product/` | What Shahin is, services, audiences, pricing/plans, FAQ, privacy/security, onboarding, public testimonials. |
| `03-app/` | Curated Android app source, UI copy, launcher/widget assets, Lottie, and synthetic public dashboard screenshots. |
| `04-video/` | Creative brief, 30 s and 15 s storyboards, FA/EN scripts, shot list, AI prompt, export specs, Bazaar listing guide. |
| `05-references/` | Provenance, source URL list, what was reused/excluded, and the Bazaar requirements quote. |

## Source-of-truth order

When two files disagree, use this order:

1. **Brand and tone** — `01-brand/brand-book.md`, `ux-writing.md`, `product-personality.md`.
2. **Visual system** — `01-brand/palette.md`, `typography.md`, `motion.md`, `01-brand/tokens/`.
3. **Product facts and claims** — `02-product/`.
4. **App behaviour and UI copy** — `03-app/`.
5. **Video execution** — `04-video/`.

## Important caveats

- **Screenshots are synthetic.** The dashboard images under `03-app/screenshots/` come from the
  public website's marketing captures and use synthetic data. The app has no native screenshots;
  it is a WebView shell around the dashboard plus a home-screen widget.
- **The app is a companion.** It requires a Shahin account and shows the web dashboard. It has no
  native session replay, no notifications and no in-app purchases.
- **Store builds sell nothing.** Bazaar and Myket builds deliberately carry no billing SDK;
  purchases happen on the website only in the direct build. Do not imply in-app purchase in a
  Bazaar video or listing.
- **Fonts.** Roboto is included under Apache-2.0. The licensed Persian families (IRANSansX,
  Kalameh, Yekan) are **not** redistributed here; see `01-brand/fonts/README.md`.
- **No secrets or customer data.** The Android source is included for context with the AppMetrica
  key redacted; build tooling, keystores, env files and internal docs are excluded.

## Provenance

Created 2026-12-08 from the Shahin platform monorepo and the Shahin brand assets in
`somemotion`. Exact source paths and the exclusion list are in
[`05-references/provenance.md`](./05-references/provenance.md).

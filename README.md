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
2. [`04-video/issue-868-scenario.md`](./04-video/issue-868-scenario.md) — the authoritative
   five-step scenario and the 30-second DoD.
3. [`04-video/pm-caption.md`](./04-video/pm-caption.md) — the approved text below the video and
   its scene mapping.
4. [`04-video/creative-brief.md`](./04-video/creative-brief.md) — goal, audience, message,
   deliverables.
5. [`04-video/storyboard-30s.md`](./04-video/storyboard-30s.md) and
   [`04-video/script-fa.md`](./04-video/script-fa.md) — the 30-second master and the full Persian
   script (the full English version is `script-en.md`).
6. [`04-video/ai-generation-prompt.md`](./04-video/ai-generation-prompt.md) — the ready-to-use
   prompt for a motion video builder AI.
7. [`04-video/bazaar-listing.md`](./04-video/bazaar-listing.md) — Bazaar media requirements,
   Aparat workflow and listing copy.

## What is inside

| Folder | Contents |
| --- | --- |
| `01-brand/` | Brand book, personality, UX-writing guide, exact palette, typography, motion, logos, patterns, mascot art, design tokens. |
| `02-product/` | What Shahin is, services, audiences, pricing/plans, FAQ, privacy/security, onboarding, public testimonials. |
| `03-app/` | Curated Android app source, UI copy, launcher/widget assets, Lottie, and synthetic public dashboard screenshots. |
| `04-video/` | Issue-868 scenario, PM caption, creative brief, 30 s master + 15 s social cut, full FA/EN scripts, shot list, ready AI prompt, export specs, Bazaar listing guide, and a separate Video-dashboard brief. |
| `05-references/` | Provenance, source URL list, what was reused/excluded, and the Bazaar requirements quote. |

## Source-of-truth order

When two files disagree, use this order:

1. **Brand and tone** — `01-brand/brand-book.md`, `ux-writing.md`, `product-personality.md`.
2. **Visual system** — `01-brand/palette.md`, `typography.md`, `motion.md`, `01-brand/tokens/`.
3. **Product facts and claims** — `02-product/`.
4. **App behaviour and UI copy** — `03-app/`.
5. **Video execution** — `04-video/`.

## Live links

- **Cafe Bazaar app page:** <https://cafebazaar.ir/app/live.shahin> (verified live, 2026-12-08).
- **Telegram:** <https://t.me/shahin_analytics> / `@shahin_analytics`.
- **Website:** <https://shahin.live> · **Dashboard:** <https://my.shahin.live>.

## Important caveats

- **The issue-868 cut is 30 seconds.** The primary deliverable is a 30.0 s video (hard cap) that
  follows the five steps in order; an optional extended cut may run to 40 s. Both a full Persian
  and a full English version are required.
- **The video must be recorded, not generated.** The five-step app flow is real UI; record it on a
  demo/internal project. AI is for motion/graphics only. The PM's reference recording contains
  customer data and must not be reused.
- **PM review before publishing.** Issue 868 requires the final file to be shared with the PM.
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

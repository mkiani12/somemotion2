# Provenance

This repository is a curated snapshot built on **2026-12-08** from the Shahin platform monorepo
and the Shahin brand material in `somemotion`. It is context, not a source of truth for a live
deployment.

## What was copied, and from where

| Destination | Source |
| --- | --- |
| `01-brand/brand-book.md`, `product-personality.md`, `ux-writing.md`, `reference/brand-presentation.html` | `product/product-document/Brand-Product-Identity/` |
| `01-brand/logos/`, `patterns/`, `mascot/` | `product/design-system/assets/brand/`, `product/product-document/Brand-Product-Identity/Brand-Assets/`, `.../assets/` |
| `01-brand/tokens/` | `product/design-system/tokens/` |
| `01-brand/fonts/Roboto-Regular.woff2` | `product/design-system/assets/fonts/` (Apache-2.0) |
| `01-brand/palette.md`, `typography.md`, `motion.md` | Distilled from `product/design-system/tokens/*.spec.md`, `apps/front-cp/app/theme/*.ts`, `client-apps/android/app/src/main/res/values/colors.xml` |
| `02-product/services.md` | `product/product-document/Shahin-Services/Services-Document.md` |
| `02-product/user-journeys.md` | `product/product-document/Identity-Service/User-Journey-Workflows.md` |
| `02-product/what-is-shahin.md`, `audiences.md`, `pricing-and-plans.md`, `testimonials.md`, `faq.md`, `privacy-and-security.md`, `onboarding.md` | Public copy from `apps/front-office/app/locales/{en,fa}/index.ts`, `apps/front-office/app/utils/pricingPlans.ts`, `product/product-document/Brand-Product-Identity/Brand-Book.md`, `product/product-document/Help-Center/` |
| `03-app/app-shell-and-menu.md` | Live sidebar components (`layout/sidebar/`, `Header.vue`, `HeaderContent.vue`, `useSidebarModules.ts`, `sidebarItem.ts`) and the FA/EN `sidebar` locale block. |
| `03-app/menu-redesign/` | Approved design handoff `product/design-document/menu-redesign/final/` (project names replaced with synthetic ones; English/LTR mocks). |
| `03-app/source/android/` | `client-apps/android/` (curated; see exclusions) |
| `03-app/ui-copy/` | `client-apps/android/app/src/main/res/values/strings.xml`, `values-fa/strings.xml` |
| `03-app/screenshots/` | `apps/front-office/public/images/{dash-shots,feature-shots,perf-shots,seo-shots,sr-shots}`, `apps/front-office/app/assets/images/*.svg` |
| `03-app/icons/` | `client-apps/android/app/src/main/res/drawable/`, `app/src/prod/res/mipmap-*`, `app/src/main/assets/` |
| `04-video/issue-868-scenario.md` | Internal tracking issue 868 (Shahin platform, sprint 44); the scenario and DoD are reproduced without the internal GitLab URL. |
| `04-video/pm-caption.md` | Owner/PM-provided launch caption and the live Bazaar/Telegram links. |
| `04-video/bazaar-listing.md` | Cafe Bazaar developer docs (see `bazaar-sources.md`) and the live app page. |

## Deliberately excluded

- **Secrets:** keystores, `sign.jks`, `.env*`, `local.properties`, CI secrets, the AppMetrica key
  (redacted to `YOUR_APPMETRICA_API_KEY`), certificate fingerprints.
- **Customer data:** `somemotion/guide/images/**` (real production screenshots with a customer
  domain and traffic) and any live captures.
- **Internal planning:** PRDs, sprints, backlogs, strategy decks, decision logs, internal
  architecture docs and `.claude/` agent instructions.
- **Licensed fonts:** IRANSansX, Kalameh and Yekan binaries (see `01-brand/fonts/README.md`).
- **Third-party trademarks:** client logos, competitor logos, AI-tool logos.
- **Dashboard-video package:** the somemotion guide, demo, technical docs and report-builder
  bundle (this pack is for an app promo, not the Video Analytics dashboard).
- **Build output:** `build/`, `.gradle*`, `.android-docker/`, `.kotlin/`, `.idea/`, APKs.

## Caveats

- The app source is a reference snapshot; fonts and the AppMetrica key are removed, so it does not
  build as-is.
- The screenshots are public marketing captures with synthetic data.
- Prices, plan limits, trial terms and legal claims can change; re-verify before publishing.
- The brand book and personality guide predate some UI decisions; `palette.md` resolves the orange
  conflict in favor of `#FF5C2F`.

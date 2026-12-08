# Context manifest

A quick index of every file an agent may need, one line each. Paths are relative to the repo
root.

## Root

| File | Purpose |
| --- | --- |
| `README.md` | What this repo is, how to start, caveats. |
| `AGENTS.md` | The rules and workflow for the AI video agent. |
| `NOTICE.md` | Ownership, no-license notice, third-party attribution. |
| `manifest.md` | This index. |

## 01-brand

| File | Purpose |
| --- | --- |
| `01-brand/README.md` | Brand asset guide and logo usage. |
| `01-brand/brand-book.md` | Essence, personality, values, audience matrix, promise, story, verbal identity. |
| `01-brand/product-personality.md` | Mascot look, poses, dialogue, 3D production rules. |
| `01-brand/ux-writing.md` | In-product and marketing copy rules; tone by state; bilingual rules. |
| `01-brand/palette.md` | Canonical colors, gradients, chart palette, usage. |
| `01-brand/typography.md` | Fonts, scale, weights, RTL/bilingual rules. |
| `01-brand/motion.md` | Motion personality, durations, easing, reduced motion, mascot motion. |
| `01-brand/fonts/README.md` | What is included, what is licensed, how to supply fonts locally. |
| `01-brand/logos/` | Official wordmarks and logomarks (light/dark, FA/EN, black/white). |
| `01-brand/patterns/` | Brand patterns (black/orange/silver, SVG+PNG). |
| `01-brand/mascot/` | Mascot reference art. |
| `01-brand/reference/brand-presentation.html` | Visual brand deck (reference). |
| `01-brand/tokens/` | Canonical CSS tokens, type/color/motion/dataviz specs, ECharts theme. |

## 02-product

| File | Purpose |
| --- | --- |
| `02-product/README.md` | Product context map and source notes. |
| `02-product/what-is-shahin.md` | Canonical short/long description, promise, values, differentiators. |
| `02-product/services.md` | Analytics, Performance, SEO, Events, Identity, Integrations, Billing. |
| `02-product/user-journeys.md` | Product user flows. |
| `02-product/audiences.md` | CEO / PM / tech-lead messages, verbatim FA + EN. |
| `02-product/pricing-and-plans.md` | Public plans, prices, limits, trial. |
| `02-product/testimonials.md` | Public testimonials (consent warning + anonymized forms). |
| `02-product/faq.md` | Public account/project/billing FAQ. |
| `02-product/privacy-and-security.md` | Public privacy/security claims; store-build billing rule. |
| `02-product/onboarding.md` | Project setup and app first-run steps. |

## 03-app

| File | Purpose |
| --- | --- |
| `03-app/README.md` | App truth: features, non-features, identity, source map. |
| `03-app/app-shell-and-menu.md` | The live shell and the full rail+panel menu: FA/EN labels, routes, visibility. |
| `03-app/menu-redesign/` | Approved final menu mocks: mobile drawer, responsive base, engineering spec. |
| `03-app/ui-copy/onboarding-and-widget-copy.md` | Exact FA/EN intro, widget, login and error strings. |
| `03-app/screenshots/README.md` | Screenshot library: sets, variants, synthetic-data note. |
| `03-app/screenshots/{dash,feature,perf,seo,sr}-shots/` | Dashboard/feature screenshots (light/dark, FA/EN). |
| `03-app/screenshots/marketing/*.svg` | Brand-safe product illustrations. |
| `03-app/screenshots/app/*.png` | Intro stickers. |
| `03-app/icons/README.md` | Launcher, widget and Lottie usage. |
| `03-app/icons/launcher/` | Launcher icon by density. |
| `03-app/icons/lottie/` | Launch and no-internet animations. |
| `03-app/source/android/` | Curated app source (reference; fonts and key removed). |

## 04-video

| File | Purpose |
| --- | --- |
| `04-video/README.md` | Video plan map and read order. |
| `04-video/issue-868-scenario.md` | Authoritative five-step scenario and 30-second DoD. |
| `04-video/pm-caption.md` | Approved caption below the video + scene mapping + live links. |
| `04-video/creative-brief.md` | Goal, audience, message, format, must-show/must-not. |
| `04-video/storyboard-30s.md` | 30-second five-step master with FA/EN text and VO. |
| `04-video/storyboard-15s.md` | Optional 15-second social cut. |
| `04-video/script-fa.md` | Full Persian voiceover and on-screen text by timecode. |
| `04-video/script-en.md` | Full English voiceover and on-screen text. |
| `04-video/shot-list.md` | Exact assets and the demo-project recording steps. |
| `04-video/ai-generation-prompt.md` | Ready-to-use prompt for a motion video builder AI. |
| `04-video/specs.md` | Export, aspect-ratio, audio, safe-area and multi-screen specs. |
| `04-video/bazaar-listing.md` | Bazaar URL, Aparat workflow, listing copy and release notes. |
| `04-video/prompt-video-dashboard.md` | Separate 1:30+ Video Analytics dashboard brief (not this video). |

## 05-references

| File | Purpose |
| --- | --- |
| `05-references/provenance.md` | Source paths and the exclusion list. |
| `05-references/bazaar-sources.md` | Bazaar requirement quote and URLs. |
| `05-references/somemotion-reuse.md` | What was reused from `somemotion`, what was excluded and why. |

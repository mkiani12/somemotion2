# Pricing and plans

Public plans from the pricing page and `apps/front-office/app/utils/pricingPlans.ts`. Prices are
in **Toman**. **Re-verify against <https://shahin.live/fa/pricing> before publishing**; they can
change.

## Regular users

| Plan | Price / month | What it is for |
| --- | --- | --- |
| **Free** | 0 | A starting point for traffic analysis and technical health monitoring. Analytics up to **500,000 pageviews/month**. |
| **Plus** | 2,500,000 | Advanced performance and UX monitoring for teams focused on technical stability and conversion. |
| **Pro** | 3,500,000 | Complete control of data flow and technical stability; the recommended plan for analytical depth. |

## CMS users

| Plan | Price / month | What it is for |
| --- | --- | --- |
| **Free** | 0 | Unlimited traffic monitoring, exclusively for Asam ecosystem users. |
| **Pro** | 2,000,000 | Full technical and content-strategy control for executive management and unlimited growth monitoring. |

## Trial

The public landing copy advertises a **7-day free trial, no card required**. Confirm this is still
current before using it in a video.

## Feature map (public copy, condensed)

- **Analytics** — real-time and historical, audience, acquisition/UTM, user journey, activity
  patterns, session replay, pages, tags, kiosk.
- **Performance** — Core Web Vitals, infrastructure/network, render/interaction.
- **SEO** — Search Console, site structure, content lifecycle, action queue.
- **Team access** — plan-dependent number of users.
- **Kiosk mode** — full-screen stats for large displays.
- **Session replay** — plan-dependent retention and monthly session count.

Exact per-plan limits live in `pricingPlans.ts`; the comparison table is on the public pricing
page. Do not invent a limit.

## Store rule

Bazaar and Myket builds **sell nothing** and carry no billing SDK. Never show a price, a buy
button or a checkout in a Bazaar listing or video. The direct APK (shahin.live download) is the
build that sells plans through Zibal.

## Sources

- `apps/front-office/app/locales/en/index.ts` (`pricingPage`)
- `apps/front-office/app/utils/pricingPlans.ts`
- `apps/front-office/app/pages/pricing.vue`

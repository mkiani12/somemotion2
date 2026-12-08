# What was reused from `somemotion`

`somemotion` is a package for the **Shahin Video Analytics dashboard** (a product feature), with
brand assets, business docs, technical docs and an offline HTML demo. It is not a promo-video
package. This repository reuses the Shahin-wide material and excludes the dashboard-video package.

## Reused

- The **brand identity** (Brand Book, Product Personality Guide) — the same canonical files exist
  in the monorepo's `product/product-document/Brand-Product-Identity/`; the monorepo versions were
  used.
- The **official logos and patterns** — the same SVGs/PNGs as the monorepo's design-system brand
  assets; the canonical design-system set was used.
- The **design tokens and chart convention** — confirmed against the monorepo's
  `product/design-system/tokens/`; the canonical tokens were used.
- The **customer-data warning** — the 13 production screenshots in `somemotion/guide/images/`
  contain a real customer's domain/traffic and must not be republished. This pack uses the public
  synthetic marketing screenshots instead.

## Excluded

- `somemotion/guide/**` — live dashboard walkthrough + production screenshots with customer data.
- `somemotion/technical-docs/**` — video-dashboard engineering, internal paths and customer hosts.
- `somemotion/business-docs/**` — Video Analytics PRDs/event catalog and internal drafts.
- `somemotion/demo/**` — the wireframe demo, report-builder bundle, ECharts, AI-tool logos.
- `somemotion/README.md` — describes the dashboard package, not this app-promo context.

## Why

The target is an **Android app release / Cafe Bazaar promo**, not a Video Analytics dashboard
explainer. Including the dashboard package would add customer data, internal engineering detail
and third-party assets that are irrelevant or unsafe for a public repo.

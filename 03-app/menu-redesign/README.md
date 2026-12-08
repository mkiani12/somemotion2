# Approved menu mocks (final)

The design handoff for Shahin's unified navigation: the shell, the rail + panel menu and the mobile
drawer. These are **design references**, not the live app; the live implementation is
`apps/front-cp/app/components/layout/sidebar/`.

## Open

| File | What it is |
| --- | --- |
| `mobile-b-drawer.html` | **Variant B — the approved mobile drawer.** A hamburger opens the whole two-tier drawer: the module rail + the panel. This is the live mobile pattern. |
| `shahin-final.html` | The shared responsive base (desktop/tablet) without the mobile navigation. |
| `components.html` | The engineering spec with live previews, code tabs, anatomy/states/responsive notes, light and dark. |

Open `mobile-b-drawer.html` in a browser and use its controls to switch modules, projects, theme and
size. The desktop rail + panel is visible at ≥1100 px; the drawer is the ≤767 px behavior.

## What matches the live app

- **Rail + panel.** The rail carries the modules (Analytics, Performance, SEO, Projects, Billing,
  Admin, Support); the panel carries the selected module's pages. The live components are
  `LayoutSidebarRail` + `LayoutSidebarPanel`.
- **Project selector + add project** at the top of the panel; **usage/plan** at the bottom.
- **Hamburger drawer on mobile**, full-height rail + panel, scrim and scroll lock.
- **Header:** project name, online users, search, help, user menu.

The label/route/visibility source is [`../app-shell-and-menu.md`](../app-shell-and-menu.md).

## Important differences from the live app

- These mocks are **English/LTR** design handoffs. The live app is **FA/EN and RTL**; the Persian
  labels are in `../app-shell-and-menu.md`.
- The mocks show Billing and Admin so the design is complete. The **Bazaar/Myket builds hide
  Billing**, and **Admin is super-admin-only**. Do not show them in the app launch video.
- The mocks use synthetic project names (`Example Site`, `Example Shop`, `Example News`,
  `Example Blog`); no customer domain, phone number or personal data is included.
- The mock loads Roboto from Google Fonts; offline it falls back to the system UI. The repo's
  licensed Persian font is not bundled here (see `01-brand/fonts/README.md`).

## Use in the video

The video must use a **real screen recording** of the app on a demo project, not these mocks. Use
the mocks to verify the rail/panel structure, the order of the modules and the panel layout while
recording.

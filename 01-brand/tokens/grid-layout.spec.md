# SPEC — Grid & Layout
> F6 outcome (PM-approved 2026-06-18). Grids from Figma `4:8269`; breakpoints = standard responsive tiers (DEC-023).
> Gutters/margins reference the spacing scale (F5). Author with CSS logical properties (F12). Framework-agnostic (DEC-030).

## Breakpoints · `--sh-bp-*` (standard responsive tiers — framework-agnostic, revisitable in Phase 2)
`sm` 600px · `md` 960px · `lg` 1280px · `xl` 1920px  (xs = <600)

## Grids (from Figma)
**A. General 12-column desktop**
- columns 12 · column width 80px · **gutter 24px** (`--sh-space-24`) · alignment centered
- content max-width = 12×80 + 11×24 = **1224px** → `--sh-container-max: 1224px` (round to 1280 at xl)

**B. Dashboard-with-sidebar** (matches the real app shell — verified in `shahin-dashboard`, DEC-045)
- sidebar width **256px** (`--sh-layout-sidebar: 256px`) — real app default (was 280 in Figma; reconciled to app, C6) · inline-start, sunken surface
- content area: **fluid full-width** (NOT capped) — right for analytics; padding **16px / 24px (lg)**; 12-col grid inside; default gutter **16px** (`--sh-grid-gutter`, matches app/DEC-046), overridable to 8/12/24
- this is the canonical analytics layout (sidebar nav + content grid)

### Two desktop variants (DEC-045) — implemented in `tokens/layout.css`
- **`.sh-app`** (with sidebar): `grid-template-columns: var(--sh-layout-sidebar) 1fr`; `.sh-app__sidebar` + `.sh-app__content` (fluid, padded). Collapses to single column < md (sidebar → off-canvas drawer).
- **`.sh-full`** (without sidebar): full-bleed content (blank-layout equivalent — print/kiosk/auth).
- **Container:** `.sh-container` fluid (default) · `.sh-container--form` (**1024**, left-aligned — forms/docs/wizards, matches app, DEC-046) · `.sh-container--capped` (1224 — wide dashboards) · `.sh-container--narrow` (640 — auth).
- **Helpers:** `.sh-stack` (vertical card stack), `.sh-form-actions[--sticky]` (form footer: right desktop / sticky-bottom mobile). Full pattern catalog: `docs/GRID-PATTERNS.md`.
- **Grid:** `.sh-grid` (12-col CSS grid) + `.sh-col-1..12`; RTL-safe (grid is direction-aware); stacks to full width < md.

## Layout tokens · `--sh-layout-*`
- `--sh-layout-sidebar: 280px`
- `--sh-layout-gutter: var(--sh-space-24)` (general) / `var(--sh-space-16)` (dashboard content)
- `--sh-container-max: 1224px`
- margins responsive (tighten on `sm`/`md`); use logical `margin-inline`.
- aspect-ratio helpers (`16-9`, `1-1`) as utilities 🆕.

## Notes
- The 280px sidebar pairs with the global nav component (icon rail + panel) when that lands (components phase).
- RTL: sidebar sits on the inline-start side — author with `inset-inline-start` so it flips automatically (F12).
- Column counts/widths are guidance; the actual layout uses CSS grid/flex with these tokens, not a rigid 12-col framework.

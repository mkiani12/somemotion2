# MIGRATION MAP — legacy → canonical
> Phase 2 / T5. How the `shahin-dashboard` (and other apps) move off scattered/legacy
> names onto the canonical token system. Apps adopt gradually; no framework bridge (DEC-030).
> Bilingual (DEC-007).

## General principle
Every legacy or ad-hoc value in the app maps to one canonical token. During the transition period,
temporary aliases can be defined that point a legacy name at the new token; they are then removed gradually.

## Color — primitive
| Legacy (app) | Canonical | Note |
|---|---|---|
| `#FFF7F4` (`primary-tint-01`, `surfaceBrandLv2`) | `--sh-primary-tint-1` (#FFEFEA) | snapped (DEC-014) |
| `#DEEFFE` (`info-lighten-1`) | `--sh-info-tint-2` (#DFEFFE) | snapped |
| `#FAFAFA` (`second-gray`, `item-list`) | `--sh-neutral-01` | alias |
| `customOrange #E2B400` | `--sh-dataviz-cat-6` | rehomed to data-viz (DEC-014) |
| `color-03 #85858B` | `--sh-neutral-07` (≈) | confirm usage |
| `color-04 #d8d8d8` | `--sh-neutral-04` (≈) | confirm usage |
| `shadow-menu #d3d3d340` | `--sh-color-overlay` / `--sh-elevation-*` | not a color |
| `neutral-01..13`, `Neutral/NN` | `--sh-neutral-01..13` | 1:1, exact |
| `error/success/warning/info` Lv* | `--sh-{state}-*` | exact subset |

## Color — semantic (Vuetify theme keys → canonical roles)
The app's `surfaceNeutralLv*` / `contentNeutralLv*` / `borderNeutralLv*` map to our cleaner role set:
| App role (example) | Canonical semantic |
|---|---|
| `surfaceNeutralLv1/2` (page/card) | `--sh-color-surface-base` / `-raised` |
| `surfaceNeutralLv3/5` (sunken) | `--sh-color-surface-sunken` |
| `contentNeutralLv9` (primary text) | `--sh-color-content-primary` |
| `contentNeutralLv4` (secondary) | `--sh-color-content-secondary` |
| `borderNeutralLv1` | `--sh-color-border-subtle` |
| `primary` (#FF5C2F) | `--sh-color-brand` / `--sh-primary` |
> The app's 17-level surface / 19-level content ladders collapse into the canonical role set
> (base/sunken/raised/overlay + primary/secondary/tertiary/disabled). Map by intent, not by number.

## Spacing / radius / type
- App ad-hoc paddings/margins → nearest `--sh-space-*` (4px grid).
- `vuetify-variables` radius (4/8/12/16) → `--sh-radius-*` (1:1).
- App type (`h4`,`h7`, body) → `--sh-text-*` roles (F3).

## Charts
- Any hand-coded chart colors → `shahin-light`/`shahin-dark` ECharts themes (DEC-031). Remove inline hex.

## Retirement process (Rule 9 / DEC-014)
1. Add the canonical token; alias the legacy name to it (temporary).
2. Replace usages file-by-file.
3. Remove the alias once usage = 0. Log each retirement in DECISIONS.

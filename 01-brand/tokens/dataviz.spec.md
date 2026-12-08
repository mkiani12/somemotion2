# SPEC — Data-Visualization tokens

> **⚠️ Superseded (2026-11-10).** The chart palette, chrome, tooltip, legend, states and per-chart-type rules now come from the chart style convention: [`product/design-document/chart-convention/`](../../design-document/chart-convention/). Where this spec disagrees, the convention wins. The main conflicts are the brand orange as `cat-1` (the convention keeps brand orange out of the chart canvas), the 8-color categorical set (the convention uses a fixed 6-color ramp plus "Other"), the dashed grid (the convention uses a solid, horizontal-only grid) and Viridis as the default heatmap ramp (the convention uses a 5-step blue ramp). A full rewrite of this spec and of `echarts-theme.js` is deferred.
> F2 outcome (PM-approved 2026-06-18). The chart color + structure system for Shahin's analytics.
> Built fresh (absent in Figma & app). Basis: Carbon data-viz, ColorBrewer, Okabe-Ito/Paul-Tol (CVD-safe).
> Kept SEPARATE from UI semantic colors (a series color must never read as "good/bad").

## Categorical — distinct unordered series · `--sh-dataviz-cat-*`
Brand-anchored, colorblind-safe (Okabe-Ito/Tol basis with brand as the vermillion anchor). 8 series; beyond 8 → group tail as "Other" (`cat-other`).
1. `cat-1` #FF5C2F — brand (anchor)
2. `cat-2` #0072B2 — blue
3. `cat-3` #009E73 — green/teal
4. `cat-4` #56B4E9 — sky
5. `cat-5` #CC79A7 — purple
6. `cat-6` #E2B400 — gold (rehomes orphaned `customOrange`, DEC-014)
7. `cat-7` #6A4C93 — violet
8. `cat-8` #7C7C7C — neutral (`cat-other`)
> ⚠️ Phase 5: validate the full set under deuteranopia/protanopia/tritanopia + grayscale; tune any colliding pair. One value → one color across ALL charts (stable assignment).

## Sequential — ordered low→high · `--sh-dataviz-seq-*`
- `seq-brand-*`: single-hue brand ramp (`primary-tint-1` → `primary-shade-6`) for on-brand intensity maps.
- `seq-viridis-*`: Viridis stops (perceptually uniform, CVD-safe) — `#440154 #482878 #3E4A89 #31688E #26828E #1F9E89 #35B779 #6DCD59 #B4DE2C #FDE725`. Default for non-brand heatmaps.
- Store as a ramp; sample N stops at render.

## Diverging — meaningful midpoint · `--sh-dataviz-div-*`
- `div-blue-orange`: blue `#0072B2` ↔ neutral center ↔ brand `#FF5C2F`. **Never red↔green.**

## Semantic data colors · `--sh-dataviz-data-*`
Reuse state ramps for meaning, ALWAYS with redundant encoding (shape/sign/label):
- `data-positive` #4CAF50 (success) · `data-negative` #FF6666 (error) · `data-warning` #D56A32 · `data-info` #5CADF9 · `data-neutral` #9A9A9A (neutral-06).
- `data-null` (missing) → neutral-04 #E0E0E0 + hatched pattern (never a categorical color).

## Structural / chart-chrome tokens · `--sh-chart-*` (from neutrals, re-tuned for dark)
| Token | Light | Note |
|---|---|---|
| `chart-grid` | neutral-03 #EEEEEE | 1px, minor < major; often dashed |
| `chart-axis` | neutral-06 #9A9A9A | ≥3:1 contrast (a11y) |
| `chart-tick-label` | neutral-08 #666666 | tabular-nums, numeric ticks mono |
| `chart-zero-line` | neutral-08 #666666 | heavier than grid |
| `chart-threshold` | info-shade-2 #376895 | dedicated accent, never a series color |
| `chart-area-fill` | series @ opacity **0.12** | |
| `chart-line-width` | 2px | |
| `chart-tooltip-surface` | neutral-white / (dark) neutral-12 | + border neutral-03, elevation (F8) |
| series state: hover | full color | |
| series state: muted | opacity **0.3** | when another series selected |
| series state: selected | +1px stroke / marker | |

> Dark mode: a DEDICATED palette (re-tuned saturation/lightness), NOT inverted. Dark bg = neutral-13/12, not pure black. Tokenize both themes (F11).

## Rendering engine — Apache ECharts (DEC-031)
- **All charts render with Apache ECharts** (framework-agnostic JS; works in pure HTML/JS and inside any future Shahin framework).
- These tokens are the SOURCE; they compile into **two registered ECharts themes** (`shahin-light`, `shahin-dark`):
  - `color: [cat-1..cat-8]` (categorical) · `visualMap` ramps ← sequential/diverging.
  - `textStyle.fontFamily` ← `--sh-font-fa`/`--sh-font-en` (locale); axis/legend/tooltip type ← chart typography tokens.
  - `axisLine`/`splitLine`/`axisTick`/`axisLabel` ← `chart-axis`/`chart-grid`/`chart-tick-label`.
  - `tooltip`/`legend` surfaces ← chart-chrome tokens; `series.emphasis`/`blur` ← hover/muted states.
  - number formatting via `Intl` (locale numerals, DEC-019); tabular labels.
- a11y rules below still apply on top of ECharts (markers/labels for never-color-alone; data-table fallback alongside the canvas; keyboard/`aria`).
- Token → ECharts-theme generation is a Phase-2/Phase-5 build step (one source of truth, no hand-tuned chart colors).

## Enforced accessibility rules (DEC-016 — guardrails, no opt-out without PM)
1. **Never color-alone:** every categorical/semantic encoding pairs color with shape (▲▼/marker), sign (+/−), pattern, or direct label.
2. **CVD + grayscale validated:** every palette passes deuteranopia/protanopia/tritanopia + grayscale simulation.
3. **Contrast:** axis/tick/graphical objects ≥ **3:1** (WCAG 1.4.11); adjacent pie/donut slices ≥3:1 or white gap.
4. **Data-table fallback:** every chart offers the underlying data as an accessible table.
5. **Direct labeling > legend** where feasible (label at line-end / slice); accessible tooltips + keyboard nav.
6. **Dedicated dark-mode palette** (not inverted).
7. **Number formatting:** tabular-nums; locale-aware separators; K/M/B autoscale (1 decimal); consistent sig-figs per chart.

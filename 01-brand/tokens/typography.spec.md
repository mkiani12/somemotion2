# SPEC — Typography (Tier 1 + roles)
> F3 outcome (PM-approved 2026-06-18). Exact scale from Figma `4:8905`; extended for dashboards.
> Per-script line-height (DEC-018): Persian = Figma's (tall, correct); Latin = tightened for body.
> ✅ = exact from Figma · 🆕 = proposed extension (validate in Phase 2/5).

## Font families
- `--sh-font-fa: "IRANSansX", "Vazirmatn", system-ui, sans-serif` — Persian primary (Vazirmatn = variable fallback).
- `--sh-font-en: "Roboto", system-ui, sans-serif` — Latin.
- Numeric: SAME families + `font-variant-numeric: tabular-nums` (no separate mono — Persian monospace is rare). Numerals policy → F4.
- ⚠️ Confirm IranSansX ships weights 400/500/600/700.

## Weights
`regular 400` · `medium 500` · `semibold 600` 🆕 · `bold 700` 🆕  (Figma uses only 400/500)

## Roles — size / weight / line-height(FA) / line-height(EN)
**Display 🆕 (KPI numbers, hero metrics) — semibold 600**
- `display-1`: 48 / 600 / 60 / 56
- `display-2`: 40 / 600 / 52 / 48

**Heading ✅ (medium 500) — leading same both scripts (already balanced)**
- `heading-1`: 36 / 500 / 54 · `heading-2`: 31 / 500 / 46 · `heading-3`: 27 / 500 / 40 · `heading-4`: 24 / 500 / 36
- `heading-5`: 21 / 500 / 32 · `heading-6`: 18 / 500 / 26 · `heading-7`: 16 / 500 / 24 · `heading-8`: 14 / 500 / 20

**Body (regular 400) — FA tall ✅ / EN tightened 🆕**
- `body-1`: 24 / 400 / **44** / 34 · `body-2`: 20 / 400 / **36** / 30 · `body-3`: 18 / 400 / **30** / 28
- `body-4`: 16 / 400 / **28** / 24 · `body-5`: 14 / 400 / **26** / 22
- (FA leading = Figma; EN leading ≈ 1.4–1.5, Phase-2 tunable)

**Button ✅ (regular 400)** — `button-1`: 16/400/26 · `button-2`: 14/400/24 · `button-3`: 12/400/20

**Caption ✅ (regular 400)** — `caption-1`: 14/400/20 · `caption-2`: 12/400/18

**Label / overline 🆕 (medium 500)** — `label-1`: 12 / 500 / 18
- Latin: letter-spacing 0.04em (overline feel). **Persian: letter-spacing 0** (cursive — F4 rule).

**Numeric / tabular 🆕** — inherits body/display sizes + `tabular-nums`; for chart ticks pairs with `--sh-chart-tick-label` (F2).
- In table cells (desktop cells and mobile table cards) a number is shown in full with thousands separators, end-aligned, never compacted to «هزار»/«میلیون» or K/M; compact numbers are for KPI tiles, chips, small cards and chart axes only. Decision: [`product/design-document/mobile-table-convention/`](../../design-document/mobile-table-convention/), rule 11 (2026-11-16).

## Notes
- Headings use the same line-height for both scripts (ratios 1.4–1.5 already balanced); only **Body** diverges per-script.
- Roboto carries `wdth 100` variation axis (cosmetic, not a weight).
- Responsive/fluid type (`clamp`) and paragraph-spacing tokens → Phase 2 (low priority).
- Letter-spacing, numerals, bidi → F4.

## ✅ Completeness verification (2026-06-18)
Re-extracted node `4:8905` exhaustively: Figma defines **exactly 4 roles** — Heading (8 steps), Button (3),
Body (5), Caption (2) — for BOTH typefaces, numerically identical, **letter-spacing 0 everywhere**, weights
Medium 500 (Heading) / Regular 400 (rest). **No** Mobile/Link/Overline/Display/Title/Subtitle/Label role
exists in Figma (Display & Label here are explicit Shahin extensions, DEC-017).
Implemented complete in `primitive.css` (all 18 leadings + sizes/weights), Latin body-leading overrides in
`semantic.css`, and applied via utility classes in `tokens/typography.css`
(`.sh-heading-1..8`, `.sh-body-1..5`, `.sh-button-1..3`, `.sh-caption-1..2`, `.sh-display-1..2`, `.sh-label-1`).

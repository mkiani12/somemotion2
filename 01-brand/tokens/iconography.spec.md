# SPEC — Iconography
> F10 outcome (PM-approved 2026-06-18). Set = **Phosphor** (Figma `4:8737`, ~140 glyphs in use; full pack available).

## Library & delivery
- **Phosphor Icons** (open-source). Default weight **Regular (outline)**; **Fill** variant for selected/active states (DEC-027) — pairs with color so active-state never relies on color alone (heuristic #6/#8, DEC-016 spirit).
- **All 1,527 regular icons are bundled** (`assets/ph-icons.js`, from `@iconify-json/ph`) and browsable on `/design-system/iconography/` (searchable grid, click-to-copy name). 256×256 viewBox, `currentColor`.
- **Delivery: inline SVG using `currentColor`** — framework-agnostic, themes automatically with color tokens (dark/light), no icon-font. (Optional SVG sprite for perf in Phase 5.)
- Do NOT recolor via fixed hex; icons inherit `color`.

## Sizes · `--sh-icon-*` (from F5)
`sm` 16 · `md` 20 (default) · `md-lg` 24 · (32 for large/empty-state). Keep Phosphor's intrinsic stroke (~1.5–2px); don't override.

## Color
Via `currentColor` → semantic icon roles (Phase 2, from F1 primitives): `icon-primary`, `icon-secondary`, `icon-subtle`, `icon-brand`, `icon-on-color`, `icon-{state}`.

## States
- default = Regular · hover/focus = color shift · **active/selected = Fill variant** (+ color).
- disabled = `icon-subtle` + reduced opacity.

## RTL mirror flag (F12) — per-icon `mirror: true|false`
- **MIRROR** (reading-direction icons): arrows (back/forward/next/prev), chevrons, caret-left/right, list-indent, breadcrumb separators, reply/share-arrow, trend arrows that imply direction-of-reading, paginator.
- **DO NOT MIRROR:** charts/graphs, media playback (play/pause/skip — always LTR), clock/timer, checkmark/x, logos, magnifier (search), numbers/badges, up/down (vertical) arrows.
- Help/info icon: mirror for Persian per Material guidance (verify visually).
- Maintain a `mirror` list in the icon registry; mirroring applied under `[dir=rtl]` (F12).

## Notes
- Custom/brand glyphs not in Phosphor (e.g. Shahin logo mark) live in `assets/` and follow the same size/color rules but are exempt from the Phosphor weight system.
- Trend ▲▼ markers used in data-viz (F2 never-color-alone) come from this set (CaretUp/CaretDown, Fill).

# SPEC — Border & Radius
> F7 outcome (PM-approved 2026-06-18). Radius scale from Figma `4:8657` + `vuetify-variables.scss`.
> Default radius **8px** (DEC-024). Author radii with logical corners for RTL (F12).

## Radius · `--sh-radius-*`
`0` 0 · `2` 2px (sm) · `4` 4px · **`8` 8px (DEFAULT)** · `12` 12px · `16` 16px · `pill` 9999px · `circle` 50%

**Default application:**
- Buttons / inputs / fields / selects → `8`
- Cards / panels / modals → `8`–`12`
- Chips / small tags → `4`
- Pills / toggles / avatar badges → `pill` / `circle`

> RTL: use logical corner props (`border-start-start-radius`, etc.) so asymmetric radii mirror (F12).

## Border width · `--sh-border-{n}`
`1` 1px (DEFAULT) · `2` 2px · `3` 3px

## Border style · `--sh-border-style-*`
`solid` (default) · `dashed` (chart gridlines, dotted dividers) · `dotted`
- Border COLORS come from the semantic tier (`border-neutral-*`, `border-brand-*` — Phase 2, from F1 primitives).
- Composite shorthand authored per component (`border: var(--sh-border-1) solid var(--sh-color-border-...)`).

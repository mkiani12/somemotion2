# SPEC — Elevation, Depth & Z-index
> F8 outcome (PM-approved 2026-06-18). Built fresh. Style: **subtle shadows** (DEC-025), dark uses surface-tint.
> Shadow base color = neutral-black `#191919`. Rehomes the old `shadow-menu` ad-hoc value (DEC-014).

## Shadow scale · `--sh-shadow-*` (light theme)
- `0` → none
- `sm` → `0 1px 2px rgba(25,25,25,0.06)`
- `md` → `0 2px 8px rgba(25,25,25,0.08)`
- `lg` → `0 8px 24px rgba(25,25,25,0.10)`
- `xl` → `0 16px 48px rgba(25,25,25,0.12)`

## Elevation levels · `--sh-elevation-*` (semantic → shadow)
| Level | Shadow | Used for |
|---|---|---|
| `0` | none | base page surfaces (flat) |
| `1` | sm | raised cards, KPI tiles |
| `2` | md | dropdowns, menus, select panels |
| `3` | lg | popovers, modals |
| `4` | xl | toasts, top dialogs |

## Dark mode
- Shadows read weakly on dark → express depth mainly via **surface-tint** (step up the neutral surface level, F11) + a faint shadow (`sm`/`md` at ~0.4 opacity black). Tokenize both themes; never reuse light shadows verbatim.

## Z-index scale · `--sh-z-*` (steps of ~10–20, room to insert)
`base` 0 · `dropdown` 1000 · `sticky` 1020 · `fixed` 1030 · `modal-backdrop` 1040 ·
`modal` 1050 · `popover` 1060 · `tooltip` 1070 · `toast` 1080
> Only these named tokens may be used for stacking — no raw z-index values in components (Rule 9 / heuristic #4).

## Blur / overlay · `--sh-blur-*`, `--sh-overlay`
- `blur-sm` 4px · `blur-md` 8px · `blur-lg` 16px (frosted overlays / scrims, `backdrop-filter`)
- `--sh-overlay` → `rgba(25,25,25,0.5)` (modal scrim / blanket; replaces ad-hoc `shadow-menu`)
- dark overlay slightly stronger (`rgba(0,0,0,0.6)`).

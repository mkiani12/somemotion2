# SPEC — Spacing & Sizing
> F5 outcome (PM-approved 2026-06-18). Base unit **4px**. One unified scale (padding folded in, DEC-022).
> Px-based names (DEC-021). Author via CSS **logical properties** so RTL is automatic (F12).

## Spacing scale (Tier 1) · `--sh-space-{px}`
`0` 0 · `4` 4 · `8` 8 · `10` 10⚠️ · `12` 12 · `16` 16 · `20` 20 · `24` 24 · `32` 32 · `36` 36 ·
`40` 40 · `48` 48 · `56` 56 · `64` 64 · `72` 72 · `80` 80 · `92` 92⚠️ · `120` 120 · `128` 128
- Values from Figma spacing ∪ padding (DEC-022); `4` added as base half-step (dashboard radius root).
- ⚠️ `10` and `92` are non-4-grid exceptions kept from Figma — flagged; Phase 5 may retire if unused.
- `36` came from the Figma padding scale (now unified).

## Semantic spacing usage (Tier 2 — applied, not new values)
Padding = spacing used as **inset**; gaps between stacked items = **stack**; in-row gaps = **inline**.
- `inset` (uniform): `padding: var(--sh-space-N)`.
- `squish` (more horizontal, e.g. buttons): `padding-block` < `padding-inline`.
- `stretch` (more vertical): `padding-block` > `padding-inline`.
- `stack` / `inline`: gap between elements (vertical / horizontal).
- **Always logical:** `padding-inline-start/end`, `margin-block`, `gap` — never left/right.

## Sizing (Tier 1) · `--sh-size-*`
- **Control heights:** `control-sm` 32 · `control-md` **40** (dashboard button height) · `control-lg` 48.
- **Target minimum (a11y):** `target-min` **44px** — ⚠️ note: 40px control < 44px touch target; resolve in F12/component contract (hit-area padding).
- **Icon sizes:** `icon-sm` 16 · `icon-md` 20 · `icon-md-lg` 24 (Phosphor set — F10).
- **Avatar:** `avatar-xs` 24 · `sm` 32 · `md` 40 · `lg` 48 · `xl` 64 (proposed 🆕, confirm in components).
- **Container/content max-widths & breakpoints** → F6 (grid & layout).
- **Density:** compact mode reduces control heights one step (dashboard already has density steps) — systematized in component contract (Phase 3).

## Notes
- Negative-space tokens (overlap) added on demand as `--sh-space-neg-{px}` if a component needs them.
- This scale serves margins, paddings, gaps, and grid gutters (F6 references it).

# SPEC — Color · Primitive palette (Tier 1)
> F1 outcome (PM-approved 2026-06-18). The canonical primitive color source of truth.
> Naming: Figma **Tint / (base) / Shade** scheme (DEC-013). Values 1:1 from Figma `4:8080`.
> Phase 2 implements these as CSS custom properties; semantic tokens (Tier 2) reference ONLY these.
> Exact prefix (`--sh-…`) ratified in Phase 3 NAMING; spec uses the PM-selected form.

## Primary (brand) — 19 steps · `--sh-primary-*`
| Token | Hex | | Token | Hex |
|---|---|---|---|---|
| `primary-tint-1` | #FFEFEA | | `primary` (base) | #FF5C2F |
| `primary-tint-2` | #FFDED5 | | `primary-shade-1` | #E14F27 |
| `primary-tint-3` | #FFCEC1 | | `primary-shade-2` | #C64724 |
| `primary-tint-4` | #FFBEAC | | `primary-shade-3` | #AC3F21 |
| `primary-tint-5` | #FFAD97 | | `primary-shade-4` | #93371D |
| `primary-tint-6` | #FF9D82 | | `primary-shade-5` | #7A2F1A |
| `primary-tint-7` | #FF8D6D | | `primary-shade-6` | #622716 |
| `primary-tint-8` | #FF7D59 | | `primary-shade-7` | #4A1F13 |
| `primary-tint-9` | #FF6C44 | | `primary-shade-8` | #362622 |
|  |  | | `primary-shade-9` | #221712 |

## Neutral — 15 steps · `--sh-neutral-*`
`white` #FFFFFF · `01` #FAFAFA · `02` #F5F5F5 · `03` #EEEEEE · `04` #E0E0E0 · `05` #B8B8B8 ·
`06` #9A9A9A · `07` #7C7C7C · `08` #666666 · `09` #4D4D4D · `10` #3A3A3A · `11` #252525 ·
`12` #202020 · `13` #1F1F1F · `black` #191919

## State — 9 steps each · `--sh-{error|success|warning|info}-*`
**Error:** tint-1 #FFF7F7 · tint-2 #FFC2C2 · tint-3 #FFA3A3 · tint-4 #FF8585 · **primary #FF6666** · shade-1 #CC5252 · shade-2 #993D3D · shade-3 #662929 · shade-4 #2D1F1F
**Success:** tint-1 #F5FBF5 · tint-2 #B7DFB9 · tint-3 #94CF96 · tint-4 #70BF73 · **primary #4CAF50** · shade-1 #3D8C40 · shade-2 #2E6930 · shade-3 #1E4620 · shade-4 #0F2310
**Warning:** tint-1 #FDF7F4 · tint-2 #F7E1D6 · tint-3 #EEC3AD · tint-4 #E29770 · **primary #D56A32** · shade-1 #AA5528 · shade-2 #80401E · shade-3 #552A14 · shade-4 #2B150A
**Info:** tint-1 #F2F9FF · tint-2 #DFEFFE · tint-3 #9DCEFB · tint-4 #7DBDFA · **primary #5CADF9** · shade-1 #4A8AC7 · shade-2 #376895 · shade-3 #254564 · shade-4 #122332

## Snap mappings (app drift → canonical) — DEC-014
- App `#FFF7F4` (brand-01 / surfaceBrandLv2 / primary-tint-01) → **`primary-tint-1` #FFEFEA**.
- App `#DEEFFE` (info-lighten-1) → **`info-tint-2` #DFEFFE**.
- App `#FAFAFA` aliases (`second-gray`, `item-list`) → **`neutral-01`**.

## Retire / relocate ad-hoc (not primitive members) — DEC-014
- `customOrange #E2B400` → not in any ramp. **Defer to F2 data-viz** (categorical/threshold accent) or map to a warning step; flagged, not silently dropped.
- `color-03 #85858B` → nearest **`neutral-07` #7C7C7C** (confirm at Phase 2 usage check).
- `color-04 #d8d8d8` → nearest **`neutral-04` #E0E0E0** (confirm at Phase 2).
- `shadow-menu #d3d3d340` → not a color primitive; becomes an **overlay/elevation** token (F8).

## Notes
- `primary-shade-8 #362622` and `-shade-9 #221712` are intentionally warm-tinted darks (per Figma), not pure neutrals — keep as-is.
- Dark theme reuses the SAME primitives; light/dark mapping is a SEMANTIC-tier concern (F11), not new primitives.
- Open for later tiers: text/icon/link color roles, interaction state-layer opacity, focus color, overlay, skeleton, gradients, opacity (semantic tier, Phase 2 + F-areas).

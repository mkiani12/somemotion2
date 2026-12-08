# Shahin palette

Canonical values from the Shahin design system (`product/design-system/tokens/`). Use these for
every frame, overlay, caption and end card. See `tokens/color.primitive.spec.md` and
`tokens/semantic.css` for the full token set.

## Brand primary and ramp

| Role | Hex | Use |
| --- | --- | --- |
| **Primary** | **`#FF5C2F`** | Logo accents, CTAs, key highlights, active states. |
| Tint 1 | `#FFEFEA` | Soft brand background, cards. |
| Tint 2 | `#FFDED5` | Borders, chips. |
| Tint 3 | `#FFCEC1` | Hover tint. |
| Tint 4 | `#FFBEAC` | Brand border. |
| Tint 5 | `#FFAD97` | Decorative. |
| Tint 6 | `#FF9D82` | Decorative. |
| Tint 7 | `#FF8D6D` | Decorative. |
| Tint 8 | `#FF7D59` | Decorative. |
| Tint 9 | `#FF6C44` | Decorative. |
| Shade 1 | `#E14F27` | Pressed/active. |
| Shade 2 | `#C64724` | Pressed/active. |
| Shade 3 | `#AC3F21` | Dark-theme brand border. |
| Shade 4 | `#93371D` | Depth. |
| Shade 5 | `#7A2F1A` | Depth. |
| Shade 6 | `#622716` | Depth. |
| Shade 7 | `#4A1F13` | Depth. |
| Shade 8 | `#362622` | Warm dark surface. |
| Shade 9 | `#221712` | Warm dark surface. |

> The mascot guide's `#F2572D` is a character-hoodie color, **not** the UI primary. Use
> `#FF5C2F` for brand moments.

## Neutral ramp

`#FFFFFF` · `#FAFAFA` · `#F5F5F5` · `#EEEEEE` · `#E0E0E0` · `#B8B8B8` · `#9A9A9A` · `#7C7C7C` ·
`#666666` · `#4D4D4D` · `#3A3A3A` · `#252525` · `#202020` · `#1F1F1F` · `#191919`

Light theme: background `#FFFFFF`, surface `#FFFFFF`/`#FAFAFA`, border `#EEEEEE`/`#E0E0E0`,
primary text `#191919`.

Dark theme: background `#191919`, surface `#202020`, elevated `#3A3A3A`, border `#3A3A3A`/
`#252525`, primary text `#FAFAFA`.

## State

| State | Hex |
| --- | --- |
| Error | `#FF6666` |
| Success | `#4CAF50` |
| Warning | `#D56A32` |
| Info | `#5CADF9` |

## Data visualization

Categorical series (light and dark):

`#FF5C2F` · `#0072B2` · `#009E73` · `#56B4E9` · `#CC79A7` · `#E2B400` · `#6A4C93` · `#7C7C7C`

- Sequential: Viridis.
- Diverging: blue ↔ orange.
- Keep chart text in the neutral content colors; reserve brand orange for the focal series.
- Full rules: `tokens/dataviz.spec.md`.

## Marketing backgrounds

- Light hero gradient (public site): `#F2F0EE` 14% → `#F6E7DD` 32% → `#F2B7AC` 70% → `#F5EAE3`
  90%.
- Dark hero gradient: `#1D1D1D` 0% → `#40200A` 40% → `#351D16` 56% → `#161514` 100%.
- A simple brand gradient `#FF5C2F → #FF8A65` may be used for accents and end cards.

## App widget accents

Use only in widget close-ups, never as general brand colors:

- Active/realtime: `#5BE6B2` → `#338D6C`
- Yesterday: `#FDC488` → `#DD964B`
- Today: `#80C4FF` → `#39A3FF`

## Contrast

Use `#191919` on `#FF5C2F` for large display text; for body text on orange, use white only at
large sizes. Check every text/background pair for at least 4.5:1 (body) or 3:1 (large text).

# 01 — Brand

The brand sources in this folder are the canonical Shahin material: identity, voice, exact
palette, type, motion, logos and patterns. Use them before any video execution file.

## Read order

1. `brand-book.md` — what Shahin is, the promise, the story, the three audiences and the
   verbal identity.
2. `product-personality.md` — the mascot: look, poses, dialogue and 3D production rules.
3. `ux-writing.md` — the writing laws and bilingual/on-screen copy rules.
4. `palette.md`, `typography.md`, `motion.md` — the visual system.
5. `logos/`, `patterns/`, `mascot/` — the actual assets.
6. `tokens/` — the CSS tokens and data-viz spec, for exact values.

## The one palette decision

Use **`#FF5C2F`** as the brand primary everywhere in the video. The older mascot guide uses a
slightly different orange (`#F2572D`) for the character's hoodie; that is a character color, not
the UI brand. The apps, the dashboard and the design system all use `#FF5C2F`.

## Logos

- Prefer the language-specific wordmarks in `logos/design-system/`:
  - `logo-fa-light.svg` / `logo-fa-dark.svg` for Persian layouts.
  - `logo-en-light.svg` / `logo-en-dark.svg` for English layouts.
- Use `Logo-Main.svg`, `Logo-Black.svg` or `Logo-White.svg` when a single-color mark is needed.
- Use `Logomark-*.svg` for app-icon-like placements and small badges.
- Do not redraw, recolor, stretch, crop or add effects. Keep clear space around the mark. Do not
  place it on a busy pattern; use a solid neutral or the orange background.

## Patterns

`patterns/` contains Pattern 1 and Pattern 2 in black, orange and silver (SVG and PNG). Use them
as low-opacity backgrounds or edge accents. Never put the wordmark on top of a busy area.

## Mascot

`mascot/` contains the reference art. The mascot is optional in the release video; if used, follow
`product-personality.md` §7 and keep it soft-3D, full-length, frontal/slightly-low camera, with
the logo on the left chest.

## Fonts

See `fonts/README.md`. Roboto is included (Apache-2.0). The licensed Persian families are not
redistributed; the owner can supply them locally.

## Sources

- Brand Book, Personality Guide and UX Writing Guide: `product/product-document/Brand-Product-Identity/`.
- Logos, patterns and fonts: `product/design-system/assets/`.
- Tokens and specs: `product/design-system/tokens/`.

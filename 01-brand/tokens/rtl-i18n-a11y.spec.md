# SPEC — RTL / i18n / Bidi + Accessibility
> F12 outcome (PM-approved 2026-06-18). Consolidates the bilingual/RTL mechanics (F4/F10/F11) + the
> accessibility baseline. Target: **WCAG 2.2 AA** (DEC-029). All enforced as guardrails (Phase 4 authoring layer).

## RTL / i18n / Bidi (enforced)
- **Author with CSS logical properties only** — `*-inline-start/end`, `*-block-start/end`, `inset-inline-*`,
  logical corner radii, `text-align: start/end`, `inline-size`/`block-size`. **No physical left/right; no separate `[dir=rtl]` stylesheet.**
- Direction + locale on `<html>`: `dir="ltr|rtl"` + `lang="en|fa"` (parallel theme axis, F11).
- **Mirroring:** per-icon `mirror` flag (F10) applied under `[dir=rtl]`; mirror reading-direction icons, NOT charts/media/clock/checkmark/logo/numbers.
- **Bidi isolation:** wrap opposite-direction inline runs (`dir="auto"` / `<bdi>`) — chart labels, table cells, usernames, URLs (F4).
- **Numerals** locale-driven via `Intl` (F4/DEC-019). **Letter-spacing 0** for Persian; **no `justify`**; no per-letter effects (F4/DEC-020).
- Sidebar/nav sit on `inset-inline-start` so they flip automatically (F6).

## Accessibility — WCAG 2.2 AA (DEC-029)
- **Contrast:** text 4.5:1 (large 3:1); non-text/UI & graphical objects (incl. chart axis/ticks) 3:1 (1.4.11). Validate every token pairing.
- **Never color-alone:** pair color with text/icon/shape/pattern (esp. data-viz, F2/DEC-016).
- **Focus visible (2.2):** every interactive element shows a focus ring; 2.4.11 focus-appearance (≥2px, sufficient contrast, not obscured).
- **Keyboard:** all interactive reachable & operable; logical tab order; `Esc` closes overlays; no keyboard traps.
- **Target size (2.5.8):** ≥24×24px minimum; prefer 44px touch — add hit-area padding to 40px controls (F5 note).
- **Reduced motion** (F9) and `prefers-contrast` (F11) respected.
- **Semantics:** correct ARIA roles/names/states; form fields have labels + programmatic error association; status messages announced (`aria-live`).
- **Images/icons:** meaningful ones have alt/`aria-label`; decorative ones `aria-hidden`.

## Focus-ring tokens · `--sh-focus-ring-*`
- `width` 2px · `offset` 2px · `color` (default `info`/brand-based, ≥3:1 on its surface) · `style` solid
- Component focus = `outline: var(--sh-focus-ring-width) var(--sh-focus-ring-style) var(--sh-focus-ring-color); outline-offset: var(--sh-focus-ring-offset);`

## Notes
- A per-component checklist (status/empty/error states, contrast, focus, keyboard, RTL, FA/EN, #gtt tooltip) enters the **component contract** (Phase 3) and the heuristics conformance checklist (`docs/HEURISTICS.md`).

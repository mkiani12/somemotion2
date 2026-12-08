# SPEC — Bilingual type mechanics (FA/EN)
> F4 outcome (PM-approved 2026-06-18). Correctness rules for Persian/Latin text. Feeds F11 (theming/
> direction) and F12 (RTL/i18n/a11y). These are enforced guardrails (the AI authoring layer, Phase 4).

## Numerals — locale-driven (DEC-019)
- **Numeral system = the active i18n locale, applied uniformly to ALL surfaces (incl. dashboards/charts/tables).**
  - `lang=fa` → Persian digits ۰۱۲۳۴۵۶۷۸۹ (0–9 in Persian script) everywhere.
  - `lang=en` → Western digits 0123456789 everywhere.
- Implement via `Intl.NumberFormat(locale)` (and `Intl.DateTimeFormat`) — NOT font features, NOT manual substitution.
- One system per render; never mix within a locale.
- Tabular alignment: pair with `tabular-nums`; confirm IranSansX exposes tabular Persian figures (else fixed-width fallback for numeric columns).

## Letter-spacing (DEC-020)
- **Persian: letter-spacing 0, always.** Any tracking token must reset to `0` under `:lang(fa)`/`[dir=rtl]` (cursive joins break otherwise).
- Latin: tracking allowed only where designed (e.g. `label`/overline 0.04em).

## Font integrity (DEC-020)
- **Persian face authoritative for the whole Arabic-script run.** Order `--sh-font-fa` so a Latin/system fallback cannot be matched mid-word (breaks cursive shaping across the font boundary).
- Modern Persian faces (IranSansX/Vazirmatn) carry Latin glyphs → one family can cover mixed runs; keep the Persian face first for FA surfaces.

## Bidi / mixed-direction text (DEC-020)
- CSS sets layout direction; it does NOT order inline text. Wrap opposite-direction inline runs:
  - Static: `<span dir="ltr" lang="en">…</span>`.
  - Runtime/user content (table cells, tooltips, usernames, chart labels, URLs): `dir="auto"` or `<bdi>` (first-strong heuristic).
- Prefer markup over Unicode control chars (LRI/RLI/PDI).

## Pitfalls (DEC-020 — documented guidance)
- No `text-align: justify` for Persian (kashida rivers) → use `start`.
- No per-letter visual effects on Persian (per-glyph borders/opacity/letter animation) — exposes overlapping joins.
- Parentheses/brackets are bidi-mirrored glyphs — let the bidi algorithm handle them, don't hardcode.

## Token implications
- `--sh-leading-fa-*` ≠ `--sh-leading-en-*` (F3/DEC-018).
- `--sh-tracking-*` resolves to 0 under `:lang(fa)`.
- Direction is a theme axis (F11): `[dir=rtl]` / `:lang(fa)` overrides = font-family, leading, tracking→0, numerals; layout handled by logical properties (F12).

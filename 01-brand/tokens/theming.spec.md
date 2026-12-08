# SPEC — Theming & Dark Mode
> F11 outcome (PM-approved 2026-06-18). Light + dark first-class. Default = system + user toggle + remember (DEC-028).

## Mechanism
- **Primitives are constant** (F1). **Semantic tokens** (surface/content/border/icon/etc.) carry per-theme values.
- Theme set via `data-theme="light|dark"` on `<html>`; semantic tokens defined under `:root[data-theme="light"]` / `[data-theme="dark"]`.
- **Framework-agnostic, no bridge (DEC-030):** the system emits ONLY pure CSS custom properties under `[data-theme]`. No `.v-theme--*` or any framework-specific classes. The dashboard adopts these tokens over time (Phase 6 migration); we do not maintain a permanent framework bridge.

## Default & toggle (DEC-028)
- Initial theme = `prefers-color-scheme` (system).
- User toggle overrides and is **persisted** (localStorage `sh-theme`).
- Apply `data-theme` **before first paint** (inline head script) to avoid flash-of-wrong-theme.

## Direction as a parallel theme axis (F4/F12)
- `dir` (`ltr`/`rtl`) + `lang` (`en`/`fa`) on `<html>`, independent of light/dark → **4 combinations** all must work.
- Per-locale overrides (F4): font-family, leading, tracking→0, numerals. Layout via logical properties (F12).

## Dark-mode specifics
- Depth via **surface-tint** (step up neutral surface level) + fainter shadows (F8) — not light shadows.
- **Dedicated dark chart palette** (F2) — re-tuned, not inverted.
- Backgrounds use neutral-13/12 (`#1F1F1F`/`#202020`), not pure black.
- Re-tune borders/dividers and `chart-grid`/`axis` for dark contrast.

## Future
- High-contrast theme variant = a third `data-theme="hc"` (hooked but deferred). `prefers-contrast` respected when added.

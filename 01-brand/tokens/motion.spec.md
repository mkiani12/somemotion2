# SPEC — Motion

> **Per-component decisions live in the motion map:** [`product/design-document/motion-map/`](../../design-document/motion-map/) (design-approved 2026-10-28). This spec owns the motion tokens. The motion map owns which token each component uses, plus the token changes it proposes (its section 4). If the two disagree, apply the motion map and update this spec to match.
> F9 outcome (PM-approved 2026-06-18). Built fresh. Personality: **calm & quick** (DEC-026) —
> fast, subtle, purposeful; feedback-focused; no flourish. Reduced-motion mandatory.

## Scope — where this spec governs and where it does not (PM-approved 2026-09-02)

Shahin has **two motion vocabularies**, and this is deliberate. The boundary between them is the product surface, not taste:

- **`--sh-*` (this spec) — the product realm.** Dashboard, control panel, design-system components
  (`product/design-system/`, `apps/front-cp`) and every dashboard wireframe. Personality: "calm & quick".
  Users see these movements dozens of times a day, so motion must be invisible and exist only to give feedback.
- **`--duration-*` / `--ease-*` / `--distance-*` / `--scale-*` / `--blur-*` — the marketing realm.**
  Only under `wireframes/landing/`. Based on the [transitions.dev](https://transitions.dev) scale,
  installed once in `wireframes/landing/assets/landing.css`. A landing page is a persuasion page, not an everyday
  tool, so motion there is **more expressive** and has two things this spec does not:
  open/close asymmetry (open 250ms, close 150ms) and `distance`/`scale`/`blur` dimensions as tokens.

**Practical rule:** Is the file you are editing under `wireframes/landing/`? Use `--duration-*`.
Anywhere else? Use `--sh-duration-*`. **Never mix them in one file**, and never map one onto the other —
the two scales are deliberately not equivalent (`--sh-duration-base` is 200ms; the closest thing to it on the landing scale
is `--duration-fast` at 250ms; this difference is not a bug).

Polish rules and the full tables of the landing scale: `.claude/skills/transitions-polish/SKILL.md`.

## Duration · `--sh-duration-*`
`instant` 0ms · `fast` 120ms · `base` 200ms · `moderate` 280ms · `slow` 400ms
- **Duration scales with distance/size:** small UI feedback (hover/focus) → `fast`; component
  enter/exit → `base`/`moderate`; full-surface/page transitions → `moderate`/`slow`. Keep < 500ms.

## Easing · `--sh-ease-*`
- `standard` → `cubic-bezier(0.2, 0, 0, 1)` (most transitions)
- `decelerate` (entrance, element appearing) → `cubic-bezier(0, 0, 0, 1)`
- `accelerate` (exit, element leaving) → `cubic-bezier(0.4, 0, 1, 1)`
- `emphasized` (rare, important moments) → `cubic-bezier(0.4, 0, 0.2, 1)` with `moderate`+ duration.
  Slow start, build-up, soft landing — at 20% of the time it has covered ~13% of the path, against ~50% for
  `standard` and ~63% for `decelerate`, so it reads as deliberate rather than snappy. (Until 2026-10-31 it
  shared `standard`'s curve, so "emphasis" came only from duration; changed with PM approval.)

## Common transitions (composite, guidance)
- hover/focus state: `fast` `standard` on color/background/border
- dropdown/menu open: `base` `decelerate` (opacity + small translate)
- modal/dialog: `moderate` `decelerate` in / `fast` `accelerate` out; backdrop fades with it
- toast: `base` `decelerate` in / `fast` `accelerate` out

## Reduced motion (mandatory — a11y, heuristic #1/#9)
Rule: **less motion, not zero** (PM-approved 2026-10-31; replaces the earlier blanket `0.01ms` rule,
which also removed fades and state feedback).

- **Spatial motion is removed:** translate, slide, scale and size changes jump straight to their end state.
- **Opacity and colour feedback stay,** with their normal token durations — fades, hover/focus colour,
  border and shadow changes. This is what tells the user that something changed.
- **Loops stop** after one iteration (shimmer, pulse, decorative animation).
- **Exception — essential progress indicators** (spinner) keep moving, slowed down, and opt out with
  `data-sh-motion="essential"`; a frozen spinner reads as a hang.

Global safety net, installed once in `tokens/base.css`:
```css
@media (prefers-reduced-motion: reduce) {
  *, *::before, *::after {
    transition-property: opacity, color, background-color, border-color, box-shadow, outline-color !important;
    scroll-behavior: auto !important;
  }
  :not([data-sh-motion="essential"], [data-sh-motion="essential"] *),
  :not([data-sh-motion="essential"], [data-sh-motion="essential"] *)::before,
  :not([data-sh-motion="essential"], [data-sh-motion="essential"] *)::after {
    animation-iteration-count: 1 !important;
  }
}
```
- A component that needs its own guard (e.g. to swap a slide for a fade) must place it **after** the rule it
  neutralises and with **equal or higher specificity** — a guard placed earlier, or one written as `.x i`
  against `.x i:nth-child(n)`, silently loses.
- If a scroll-reveal's end state is invisible without the transform, the guard must set the end state
  directly, otherwise the content never appears.
- RTL: directional slides use logical translate (`translateX` flips with `[dir=rtl]` handling, F12).

Visual reference of every rule on this page: design-system SPA → `/design-system/motion`.

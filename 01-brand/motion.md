# Shahin motion

The product's motion personality is **calm & quick**: fast, subtle, purposeful, feedback-first.
A marketing video may be more expressive than the product UI, but it must still feel calm — no
flourish, no rapid cuts, no hype.

## Product motion tokens

| Token | Value |
| --- | --- |
| `fast` | 120 ms |
| `base` | 200 ms |
| `moderate` | 280 ms |
| `slow` | 400 ms |
| `standard` | `cubic-bezier(0.2, 0, 0, 1)` |
| `decelerate` (entrance) | `cubic-bezier(0, 0, 0, 1)` |
| `accelerate` (exit) | `cubic-bezier(0.4, 0, 1, 1)` |
| `emphasized` | `cubic-bezier(0.4, 0, 0.2, 1)` |

- Hover/focus: `fast` standard on color/background/border.
- Menus: `base` decelerate (opacity + small translate).
- Dialogs: `moderate` decelerate in / `fast` accelerate out.

## Marketing / video motion

- The marketing realm uses a slightly more expressive scale (transitions.dev), with asymmetric
  open/close (open ~250 ms, close ~150 ms) and optional distance/scale/blur. Keep the same calm
  feel.
- Shot length: 2–3 seconds for UI shots; 4–6 seconds for the hook and the end card.
- Transitions: smooth slides, soft crossfades, gentle zooms into real UI. No whip pans, glitch
  effects, lens flares or fast stutter cuts.
- Device mockups: subtle parallax or a slow push-in; keep the UI readable.
- End card: logo settles, CTA fades in; no bouncing or spinning.

## Reduced motion

The product removes spatial motion and keeps opacity/color feedback under
`prefers-reduced-motion`. For the video, provide a captioned version and avoid motion that is the
only carrier of meaning.

## Mascot motion (if used)

- Soft 3D, Pixar-inspired, gentle shadows, flat brand lighting.
- Full-length, natural posture, frontal or slightly-low camera to create trust.
- The Shahin logo sits on the left chest.
- Use the eyes and mouth for emotion; avoid exaggerated faces and extra accessories.
- Keep the mascot out of data/metric contexts; it belongs in onboarding, empty states,
  celebrations and soft transitions.

Source: `product/design-system/tokens/motion.spec.md`,
`product/design-document/motion-map/`, and `product-personality.md` §7.

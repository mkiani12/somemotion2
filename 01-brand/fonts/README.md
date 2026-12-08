# Fonts

## Included

- `Roboto-Regular.woff2` — Latin text and numbers. Roboto is licensed under the Apache License
  2.0; see the repository `NOTICE.md`.

## Not included (licensed)

- **IRANSansX** — the canonical Persian family.
- **Kalameh** and **Yekan** — used by the Android app's native UI only.

These binaries are intentionally not redistributed in this public repository. If you have the
licensed files, place them in this folder locally (do not commit them) and reference them by
family name:

```css
--font-fa: "IRANSansX", "Vazirmatn", system-ui, sans-serif;
--font-en: "Roboto", system-ui, sans-serif;
```

If the licensed Persian font is unavailable, use a licensed Persian sans-serif (for example
Vazirmatn) and flag the substitution in the delivery notes. Never substitute Kalameh/Yekan for
marketing; they are Android-native UI fonts.

## Weights

Use 400 for body, 500 for headings and labels, 600 for display numbers, 700 sparingly. See
`../typography.md` for the full scale.

# Shahin typography

The canonical pairing is **IRANSansX** for Persian and **Roboto** for Latin. Both are used across
the dashboard and the public site. The scale below is from
`product/design-system/tokens/typography.spec.md`.

## Families

| Language | Family | Fallback | Notes |
| --- | --- | --- | --- |
| Persian | IRANSansX | Vazirmatn, system UI | Variable; use 400/500/600/700. |
| Latin | Roboto | system UI | Apache-2.0; the file is included. |
| Numbers | Same family | — | Use `font-variant-numeric: tabular-nums` in data. |

See `fonts/README.md` for what is and is not redistributed.

## Roles

| Role | Size | Weight | Line height (FA / EN) |
| --- | --- | --- | --- |
| Display 1 | 48 | 600 | 60 / 56 |
| Display 2 | 40 | 600 | 52 / 48 |
| Heading 1 | 36 | 500 | 54 |
| Heading 2 | 31 | 500 | 46 |
| Heading 3 | 27 | 500 | 40 |
| Heading 4 | 24 | 500 | 36 |
| Heading 5 | 21 | 500 | 32 |
| Heading 6 | 18 | 500 | 26 |
| Heading 7 | 16 | 500 | 24 |
| Heading 8 | 14 | 500 | 20 |
| Body 1 | 24 | 400 | 44 / 34 |
| Body 2 | 20 | 400 | 36 / 30 |
| Body 3 | 18 | 400 | 30 / 28 |
| Body 4 | 16 | 400 | 28 / 24 |
| Body 5 | 14 | 400 | 26 / 22 |
| Button 1 | 16 | 400 | 26 |
| Button 2 | 14 | 400 | 24 |
| Button 3 | 12 | 400 | 20 |
| Caption 1 | 14 | 400 | 20 |
| Caption 2 | 12 | 400 | 18 |
| Label 1 | 12 | 500 | 18 |

## Rules

- Persian letter-spacing is **0** (cursive script); Latin overline/label may use `0.04em`.
- Use Persian digits in Persian copy and Western digits in English copy.
- Numbers in data views are tabular and end-aligned; do not compact thousands in table cells.
- Never justify Persian text. Use bidi isolation when mixing Latin product names into Persian.
- For 1080p video, keep the smallest on-screen text at **24 px** or larger; captions at 32 px+.
- Do not use Kalameh or Yekan for marketing. They are Android-native UI fonts; the app's dashboard
  is a WebView using the web tokens (IRANSansX).

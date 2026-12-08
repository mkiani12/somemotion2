# Export and delivery specs

## Master (Bazaar / Aparat)

| Property | Value |
| --- | --- |
| Resolution | 1920×1080 (16:9) |
| Frame rate | 30 fps (constant) |
| Duration | 30–35 s |
| Video codec | H.264 High profile, yuv420p, 2-pass |
| Bitrate | 8–12 Mbps |
| Audio | AAC-LC, 192 kbps, 48 kHz, stereo |
| Container | MP4, faststart (`-movflags +faststart`) |
| Color | Rec.709 |
| Loudness | −14 LUFS integrated, true peak ≤ −1 dBTP |
| Filename | `shahin-app-release-16x9-fa.mp4` |

## Vertical cut

| Property | Value |
| --- | --- |
| Resolution | 1080×1920 (9:16) |
| Frame rate | 30 fps |
| Duration | 15 s |
| Bitrate | 6–8 Mbps |
| Filename | `shahin-app-release-9x16-fa.mp4` |

## Poster / thumbnail

1280×720 PNG or JPG, < 2 MB. Use the end-card composition: logo, «بدون نقطه کور.» and the CTA.

## Safe areas and readability

- Keep all text at least **5%** from the edges; 10% for the vertical cut.
- Smallest on-screen text: **24 px** at 1080p; captions 32 px+.
- One idea per frame; never show a full dashboard with unreadable table text.
- Persian is RTL; align text right, keep Latin product names isolated.
- Contrast: at least 4.5:1 for body, 3:1 for large text.

## Captions

- Burned-in Persian captions or a sidecar `.srt`; same wording as `script-fa.md`.
- English subtitle version optional; use `script-en.md`.
- Do not rely on audio alone: the Bazaar page may autoplay muted.

## Audio

- Persian VO: −16 to −14 LUFS; music bed −24 to −20 LUFS under it.
- One soft impact on the app reveal and one on the end card; no vocals in the music.
- No copyrighted music. Use a licensed or original bed.

## QA checklist

- [ ] Every claim is in `02-product/` or `03-app/`.
- [ ] Brand primary `#FF5C2F` is accurate; no clipping.
- [ ] Official logo SVG, correct variant, no distortion.
- [ ] Real UI screenshots; no AI-generated Persian text.
- [ ] No customer data, client logos or competitor names.
- [ ] No price, checkout or in-app-purchase implication.
- [ ] Text readable on a phone at 50% size.
- [ ] VO and captions match; no hedging words.
- [ ] File plays in Aparat and in a browser without errors.

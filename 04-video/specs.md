# Export and delivery specs

## Issue-868 / Bazaar cut

| Property | Value |
| --- | --- |
| Resolution | 1920×1080 (16:9) |
| Frame rate | 30 fps (constant) |
| Duration | **30.0 s hard cap** (issue 868 DoD) |
| Video codec | H.264 High profile, yuv420p, 2-pass |
| Bitrate | 8–12 Mbps |
| Audio | AAC-LC, 192 kbps, 48 kHz, stereo |
| Container | MP4, faststart (`-movflags +faststart`) |
| Color | Rec.709 |
| Loudness | −14 LUFS integrated, true peak ≤ −1 dBTP |
| Filename (FA) | `shahin-app-launch-16x9-fa.mp4` |
| Filename (EN) | `shahin-app-launch-16x9-en.mp4` |

## Extended cut (optional)

Same as above, 16:9, **≤ 40 s**. Use only if a channel needs more room; the Bazaar cut stays at
30 s.

## Other screens

| Format | Resolution | Use |
| --- | --- | --- |
| Vertical | 1080×1920 (9:16) | Reels/TikTok/Stories |
| Square | 1080×1080 (1:1) | Feed/Telegram preview |
| Desktop/TV | 1920×1080 | Bazaar/Aparat and presentations |

Re-frame from the 16:9 master; do not stretch. Keep the widget and the CTA readable in every
aspect.

## Language versions

- **FA master:** Persian VO + Persian on-screen text.
- **EN master:** English VO + English on-screen text (full localization, not subtitles).
- Both use the same timings and the five-step order.

## Safe areas and readability

- Keep text at least 5% from the edges; 10% for 9:16 and 1:1.
- Smallest on-screen text: 24 px at 1080p; captions 32 px+.
- One idea per frame; the widget settings labels must be readable at phone size.
- Persian is RTL; align right and keep Latin product names isolated.
- Contrast: 4.5:1 body, 3:1 large text.

## Audio

- VO −16 to −14 LUFS; music bed −24 to −20 LUFS under it.
- One soft impact on the headline, one on the widget reveal; a warm resolve on the CTA.
- No copyrighted track. Use a licensed or original bed.

## QA checklist

- [ ] The five issue-868 steps appear in order.
- [ ] The duration is ≤ 30.0 s (issue cut).
- [ ] The final frame is the home screen with the widget.
- [ ] Full FA and full EN versions exist.
- [ ] Real app recording; no AI-generated Persian UI text.
- [ ] No real customer domain, number or phone number.
- [ ] No in-app purchase, native session replay or notifications.
- [ ] Brand primary `#FF5C2F`; official logo; correct variants.
- [ ] Music is subtle and serious; VO is clear.
- [ ] Bazaar URL `cafebazaar.ir/app/live.shahin` is exact.
- [ ] Plays correctly on a phone, a desktop/TV, and in 9:16/1:1.
- [ ] PM review before publishing (issue 868 DoD).

# AI generation prompt — non-UI shots only

**Critical:** video models cannot render Persian UI text, logos or accurate dashboards. Generate
only backgrounds, device mockups, abstract motion and (optionally) the mascot. Composite the real
screenshots, logos and all text in post-production.

## Master prompt (paste into the tool)

> You are a senior motion designer making a 35-second product film for **Shahin**, a calm,
> premium Persian-first web-analytics platform. Create a set of 16:9, 1920×1080, 30 fps clips with
> a clean, modern SaaS aesthetic: deep neutral darks (`#191919`, `#202020`), soft off-whites
> (`#FAFAFA`, `#FFFFFF`), a single warm brand orange accent (`#FF5C2F`), rounded cards, soft
> shadows, subtle grain, no clutter. Motion is **calm and quick**: slow push-ins, soft
> crossfades, gentle parallax, no rapid cuts, no flashy 3D, no lens flares, no glitch. The camera
> moves slowly and deliberately. Lighting is soft and studio-like. Leave clean empty space for
> UI screenshots and text to be added later.
>
> **Do not render any text, letters, numbers, UI, logos, icons, charts, people, hands or faces.**
> No watermarks. No stock-footage look. No competitor branding. If the model tends to add text,
> explicitly suppress it in the negative prompt.

## Shot prompts

1. **Dark hero background (0–3 s).** A deep charcoal studio space with a very soft orange glow
   sweeping from the right; a faint grid of rounded card shapes in the far background, out of
   focus. Slow push-in. No text, no UI, no logo.
2. **Problem texture (3–7 s).** Abstract, slightly chaotic field of blurred neutral rectangles and
   thin lines, desaturated, with a single orange thread cutting through; a quick 3-frame stutter
   then calm. No numbers, no charts, no text.
3. **Phone reveal (7–11 s).** A premium dark phone mockup rising from the bottom against a soft
   gradient; screen is pure black/empty (the real login screenshot is composited later). Soft
   rim light, subtle reflection. No UI on the screen.
4. **Home screen (11–18 s).** A clean phone home-screen mockup with a soft neutral wallpaper and
   empty rounded widget slots (the real widget is composited later). Gentle parallax; the phone
   tilts slightly. No icons, no text.
5. **Dashboard stage (18–27 s).** A minimal device/desk stage with soft light and shallow depth
   of field; empty phone/tablet surfaces for real dashboard screenshots. Slow lateral drift.
6. **End card (27–35 s).** A calm dark-to-warm gradient with a subtle brand pattern at 8–12%
   opacity and empty space for the logo, promise and CTA. A thin orange line draws in. No text,
   no logo.

## Negative prompt

> text, letters, numbers, Persian/Arabic script, UI, dashboard, charts, tables, logos, icons,
> watermarks, people, hands, faces, stock photography, lens flare, glitch, fast cuts, strobe,
> neon, cyberpunk, 3D render artifacts, distorted geometry, extra fingers, low resolution,
> compression artifacts, competitor brands, price tags, shopping carts, buy buttons.

## Mascot prompt (optional, end card or intro)

> A soft-3D, Pixar-inspired friendly male analyst character, about 27, slim, light warm skin,
> dark-brown slightly tousled hair with one strand over the forehead, round black glasses, dark
> brown eyes, gentle shy smile, clean-shaven, wearing a black hoodie with **no logo** and dark
> blue jeans. Full-length, natural posture, frontal or slightly low camera, soft studio light,
> neutral dark background with a faint orange glow. Calm and precise, not goofy. No text, no logo,
> no extra accessories.

The owner can add the real logo on the chest in post; the model must not draw it.

## Workflow

1. Generate 5-second clips at 1920×1080, 30 fps, with a fixed seed for consistency.
2. Import into the editor; place the real screenshots and device frames on top.
3. Add the official logo SVG, Persian text, VO and captions in post.
4. Grade to the brand palette; protect `#FF5C2F` from clipping.
5. Export per `specs.md`; the Bazaar cut is uploaded to Aparat.

## Vertical variant

Reuse the same clips in a 1080×1920 frame; re-frame the camera prompts to “vertical 9:16, same
subject, more headroom, keep the center clear for UI”. The 15-second cut uses shots 4, 5 and 6.

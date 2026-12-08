# Cafe Bazaar sources

## Requirements quote

Fetched **2026-12-08** from the Cafe Bazaar developer documentation (the site is a Nuxt SPA; the
content is served by its WordPress API at
`https://developers.cafebazaar.ir/wp-json/wp/v2/document?per_page=100&lang=en`).

> In “Media” tab, you can manage your app media (Including icon, screenshots and video). Please
> notice that uploading an icon and at least 1 screenshot is necessary. Video for apps can be
> defined as an aparat link.

From the “How To Get Featured By CafeBazaar” page:

> App page content: The app page content should be of ample quality. Choosing a good name, icon,
> pictures, high-quality video, as well as professional descriptions on app page count here.

## What this means

- **Icon + at least one screenshot** are mandatory.
- **Video is an Aparat link**, not a Bazaar upload. Host the MP4 on Aparat and paste the link.
- A high-quality video and professional description help with featuring, but featuring is not
  guaranteed.

## Live app page

**<https://cafebazaar.ir/app/live.shahin>** — verified live (HTTP 200) on 2026-12-08. The package
is `live.shahin`.

## Links

- Live app page: <https://cafebazaar.ir/app/live.shahin>
- Developer docs: <https://developers.cafebazaar.ir/fa/guidelines/overview>
- Getting featured: <https://developers.cafebazaar.ir/fa/guidelines/getting-featured> (slug
  `getting-featured`)
- Aparat upload: <https://www.aparat.com/upload>
- Telegram: <https://t.me/shahin_analytics>

## Notes

- Bazaar's page content changes; re-check the URLs before publishing.
- Do not upload a video file directly; the Media tab expects the Aparat link.
- The app's Bazaar build is package `live.shahin`; the same signing key is used across direct,
  Bazaar and Myket channels.
- The launch video's internal DoD (issue 868) is a **≤30 s** video, five steps in order, no real
  customer data, approved by the PM before publishing. The Bazaar cut is 30 s; an optional
  extended cut may run to 40 s for other channels.
- The approved Telegram-card style is the social-card gallery
  `wireframes/release-notes-social/samples.html`, card «اپلیکیشن اندروید شاهین».

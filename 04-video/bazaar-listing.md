# Cafe Bazaar listing guide

## Live app page

**<https://cafebazaar.ir/app/live.shahin>** (verified live, HTTP 200, 2026-12-08).

The Bazaar package is `live.shahin`; the direct, Bazaar and Myket channels share one signing key.
The app page's Media tab takes the video as an **Aparat link**, not a file upload.

## What Bazaar requires (official docs)

From the Cafe Bazaar developer panel guideline (fetched 2026-12-08):

> In “Media” tab, you can manage your app media (Including icon, screenshots and video). Please
> notice that uploading an icon and **at least 1 screenshot is necessary**. **Video for apps can be
> defined as an aparat link.**

The “How To Get Featured By CafeBazaar” page adds that app-page content should be high quality: a
good name, icon, pictures, **high-quality video** and professional descriptions.

Source: <https://developers.cafebazaar.ir/fa/guidelines/overview> and
<https://developers.cafebazaar.ir/fa/guidelines/getting-featured>.

## Video workflow (issue 868)

1. **Record** the five-step scenario on a demo/internal project (see `issue-868-scenario.md`).
2. **Produce** the 30 s master in FA and EN (`creative-brief.md`, `storyboard-30s.md`,
   `ai-generation-prompt.md`).
3. **PM review** — issue 868's DoD requires the final file to be shared with the PM before
   publishing.
4. **Export** per `specs.md` (`shahin-app-launch-16x9-fa.mp4`).
5. **Upload to Aparat** (<https://www.aparat.com/upload>):
   - Title: «شاهین | اپلیکیشن اندروید شاهین منتشر شد»
   - Description: the PM caption (`pm-caption.md`) + the Bazaar link.
   - Tags: شاهین، اپلیکیشن اندروید، آنالیتیکس، سئو، ویجت، کافه‌بازار.
   - Visibility: public; enable embedding.
6. **Copy the Aparat link**, then Bazaar panel → app → **Media** → paste the link.
7. **Verify** the embedded video plays on the app page.

## PM caption (below the video)

Use the exact text in `pm-caption.md`. It is the approved caption for Telegram/Instagram and the
Bazaar description context. The video beats map to it line by line; do not contradict it.

## Screenshots (recommend 6)

Record them on the **demo/internal project** used for the video; no customer data. Suggested order:

1. **App home** — the post-sign-in dashboard.
2. **Full menu** — the side drawer with every service and dashboard.
3. **Widget settings** — website / theme / language / transparency.
4. **Home screen widget** — the widget on the home screen, app closed.
5. **Analytics** — a real dashboard (Pages or Overview).
6. **Dark mode** — the same dashboard in dark theme.

Bazaar requires at least one; six reads as a complete listing. Keep one phone frame across all six.

## App icon

Use `03-app/icons/launcher/mipmap-xxxhdpi/logo_launcher.png` as the source. Export a 512×512 PNG
per the Bazaar uploader's current requirement. Do not recolor or distort it.

## Listing copy — Persian

**Name:** شاهین

**Short description (≤80 characters):**
> تمام پنل شاهین روی گوشی شما؛ با ویجت آمار لحظه‌ای روی صفحه اصلی.

**Full description:**

> اپلیکیشن اندروید شاهین منتشر شد.
>
> با اپلیکیشن اندروید شاهین، به تمام سرویس‌ها و داشبوردهای پنل خود، با همان حساب کاربری از طریق
> گوشی دسترسی دارید. دیگر برای بررسی وضعیت سایت و دنبال کردن تغییرات آمار، نیازی نیست پشت میز
> کارتان باشید؛ هر زمان و هر جا که بخواهید، داده‌های سایت خود را بررسی کنید.
>
> با ویجت شاهین، آمار لحظه‌ای سایت را مستقیماً از صفحهٔ اصلی گوشی ببینید؛ حتی بدون باز کردن
> اپلیکیشن.
>
> • **آنالیتیکس:** بازدیدها، کاربران، منابع ورود، مسیر کاربر و بازپخش نشست
> • **سرعت:** Core Web Vitals، زیرساخت و شبکه، رندر و تعامل
> • **سئو:** سرچ کنسول، ساختار سایت، چرخه عمر محتوا و صف اقدامات
> • **ویجت صفحه اصلی** با آمار لحظه‌ای، امروز و دیروز
> • **فارسی و انگلیسی، روشن و تاریک**
>
> برای استفاده از اپلیکیشن، به حساب شاهین نیاز دارید. خرید اشتراک در این نسخه از کافه‌بازار انجام
> نمی‌شود؛ پلن‌ها از وب‌سایت شاهین قابل تهیه است.
>
> دریافت: https://cafebazaar.ir/app/live.shahin
> پشتیبانی: info@shahin.live · تلگرام: t.me/shahin_analytics

**Keywords:** آنالیتیکس، تحلیل وب، سئو، سرعت سایت، داشبورد، ویجت، اپلیکیشن اندروید، جایگزین گوگل آنالیتیکس.

**Category suggestion:** ابزارها (Tools) or کسب‌وکار (Business); confirm in the Bazaar panel.

**Privacy policy:** <https://shahin.live/fa/legal/privacy>

## Listing copy — English

**Name:** SHAHIN

**Short description:** The full Shahin panel on your phone, with a live home-screen widget.

**Full description:**

> The Shahin Android app is here.
>
> Sign in with the same account and reach every service and dashboard in your panel, from your
> phone. No need to be at your desk to check your site's status and follow the changes in your
> stats — review your site's data whenever and wherever you want.
>
> With the Shahin widget, see your site's live stats directly on your phone's home screen — even
> without opening the app.
>
> • Analytics: visits, users, acquisition, user journeys and session replay
> • Performance: Core Web Vitals, infrastructure/network, render/interaction
> • SEO: Search Console, site structure, content lifecycle and an action queue
> • Home-screen widget with live, today and yesterday stats
> • Persian/English, light/dark
>
> A Shahin account is required. This Bazaar build does not sell subscriptions; plans are available
> on the Shahin website.
>
> Get it: https://cafebazaar.ir/app/live.shahin
> Support: info@shahin.live · Telegram: t.me/shahin_analytics

## Release notes template

> **نسخه ۱.۰.x**
> • انتشار اپلیکیشن اندروید شاهین
> • دسترسی به تمام سرویس‌ها و داشبوردهای پنل با همان حساب کاربری
> • ویجت آمار لحظه‌ای روی صفحه اصلی، حتی بدون باز کردن اپلیکیشن
>
> Keep a line only if it actually shipped in this build. Do not claim the OTP autofill fix unless
> the build contains the layered-capture follow-up (!2448).

## Compliance notes

- **No in-app purchase.** Bazaar and Myket builds sell nothing; do not show a price, checkout or
  store billing flow.
- **Login required.** The app is a companion to a Shahin account; say so.
- **No real customer data.** Use the demo/internal project for the video and screenshots.
- **SMS permission.** If the build includes the layered OTP capture follow-up (!2448), the app may
  request `RECEIVE_SMS` on devices without Google Play services. It is used only for the sign-in
  code; the message is never stored or shared, and the user can decline and type the code
  manually. Declare this if the reviewer asks.
- **PM review.** Issue 868 requires the final video to be shared with the PM before publishing.

## Visual style reference

Match the approved Telegram post image (social-card gallery
`wireframes/release-notes-social/samples.html`, card «اپلیکیشن اندروید شاهین»): headline
«اپلیکیشن اندروید شاهین منتشر شد» and «دریافت از کافه‌بازار», brand orange on a dark/neutral
surface, IRANSansX, 1080×1080 source.

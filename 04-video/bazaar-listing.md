# Cafe Bazaar listing guide

## What Bazaar requires (official docs)

From the Cafe Bazaar developer panel guideline (fetched 2026-12-08):

> In “Media” tab, you can manage your app media (including icon, screenshots and video). Please
> notice that uploading an icon and **at least 1 screenshot is necessary**. **Video for apps can be
> defined as an aparat link.**

Source: <https://developers.cafebazaar.ir/fa/guidelines/overview> (content served from the
Bazaar WordPress API).

The “How to get featured” page adds that app-page content should be high quality: a good name,
icon, pictures, **high-quality video** and professional descriptions.

**Consequence:** do not upload a video file to Bazaar. Upload the MP4 to **Aparat**, set it public,
and paste the Aparat link into the app's Media tab.

## Step-by-step

1. **Export** the master per `specs.md` (`shahin-app-release-16x9-fa.mp4`).
2. **Upload to Aparat** (<https://www.aparat.com/upload>):
   - Title: «شاهین | داشبورد آنالیتیکس، سرعت و سئو در جیب شما»
   - Description: short paragraph + the app name + the Bazaar page link (once live).
   - Tags: شاهین، آنالیتیکس، سئو، سرعت سایت، ویجت، کافه‌بازار.
   - Visibility: public; enable embedding.
3. **Copy the Aparat link** (e.g. `https://www.aparat.com/v/XXXXXXXX`).
4. **Bazaar panel** → your app → **Media** tab:
   - Upload the icon and at least one screenshot.
   - Paste the Aparat link into the video field.
   - Save and preview the app page.
5. **Verify** the video plays embedded on the app page; if Aparat embedding is disabled, re-upload
   with embedding enabled.

## Screenshots (recommend 6)

Use the synthetic public screenshots in `03-app/screenshots/`; composite them in a clean phone
frame. Suggested order:

1. **Widget hero** — home screen with the Shahin widget and live numbers (`03-app/icons/widget_prev.jpg`
   reference).
2. **Pages dashboard** — `dash-shots/pages-light-fa.webp`.
3. **Performance** — `perf-shots/cwv-light-fa.webp`.
4. **SEO** — `seo-shots/queue-light-fa.webp`.
5. **Dark mode** — `dash-shots/pages-dark-fa.webp`.
6. **Login** — a real capture of the web login (phone/OTP), no customer data.

Bazaar requires at least one; six reads as a complete listing. Keep the phone frame consistent
across all six.

## App icon

Use `03-app/icons/launcher/mipmap-xxxhdpi/logo_launcher.png` as the source. Export a 512×512 PNG
on a solid or transparent background per the Bazaar uploader's current requirement. Do not
recolor or distort it.

## Listing copy — Persian

**Name:** شاهین

**Short description (≤80 characters):**
> داشبورد آنالیتیکس، سرعت و سئو همراه با ویجت آمار زنده روی صفحه اصلی.

**Full description:**

> شاهین، پلتفرم مشاهده‌پذیری و تحلیل داده برای تصمیم‌گیری مطمئن مدیران دیجیتال است. با اپلیکیشن
> اندروید شاهین، داشبورد کامل آنالیتیکس، سرعت و سئو را همراه داشته باشید و آمار لحظه‌ای، امروز و
> دیروز را با ویجت روی صفحه اصلی ببینید.
>
> • **آنالیتیکس:** بازدیدها، کاربران، منابع ورود، مسیر کاربر و بازپخش نشست
> • **سرعت:** Core Web Vitals، زیرساخت و شبکه، رندر و تعامل
> • **سئو:** سرچ کنسول، ساختار سایت، چرخه عمر محتوا و صف اقدامات
> • **ویجت صفحه اصلی** با آمار زنده، امروز و دیروز
> • **فارسی و انگلیسی، روشن و تاریک**
>
> برای استفاده از اپلیکیشن، به حساب شاهین نیاز دارید. خرید اشتراک در این نسخه از کافه‌بازار انجام
> نمی‌شود؛ پلن‌ها از وب‌سایت شاهین قابل تهیه است.
>
> پشتیبانی: info@shahin.live · تلگرام: t.me/shahin_analytics

**Keywords:** آنالیتیکس، تحلیل وب، سئو، سرعت سایت، داشبورد، ویجت، جایگزین گوگل آنالیتیکس.

**Category suggestion:** ابزارها (Tools) or کسب‌وکار (Business); confirm in the Bazaar panel.

**Privacy policy:** <https://shahin.live/fa/legal/privacy>

## Listing copy — English

**Name:** SHAHIN

**Short description:** Analytics, performance and SEO dashboard with a live home-screen widget.

**Full description:**

> Shahin is a data-visibility and analytics platform for confident decisions by digital managers.
> The Android app brings the full Shahin dashboard — Analytics, Performance and SEO — to your
> phone, with a home-screen widget for live, today and yesterday numbers.
>
> • Analytics: visits, users, acquisition, user journeys and session replay
> • Performance: Core Web Vitals, infrastructure/network, render/interaction
> • SEO: Search Console, site structure, content lifecycle and an action queue
> • Home-screen widget with live stats
> • Persian/English, light/dark
>
> A Shahin account is required. This Bazaar build does not sell subscriptions; plans are available
> on the Shahin website.

## Release notes template

> **نسخه ۱.۰.x**
> • بهبود پایداری و سرعت بارگذاری ویجت
> • اصلاح نمایش پوسته تاریک و همگام‌سازی زبان
> • بهبود تجربه ورود با کد یکبارمصرف
>
> Only keep a line if the change actually shipped in this build.

## Compliance notes

- **No in-app purchase.** Do not show prices, a checkout or a store billing flow. The Bazaar build
  sells nothing.
- **Login required.** The app is a companion to a Shahin account; say so in the description.
- **SMS permission.** If the build includes the layered OTP capture follow-up (!2448), the app may
  request `RECEIVE_SMS` on devices without Google Play services. The permission is used only to
  read the sign-in code; the message is never stored or shared, and the user can decline and type
  the code manually. Declare this in the listing's permission rationale if the reviewer asks.
- **Customer data.** Use only the synthetic screenshots in this repository.

## Source

- Bazaar developer docs: <https://developers.cafebazaar.ir/fa/guidelines/overview> (Media tab,
  fetched 2026-12-08). The “getting featured” page: `/fa/guidelines/getting-featured`.
- Aparat upload: <https://www.aparat.com/upload>.

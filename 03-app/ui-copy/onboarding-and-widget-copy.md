# Exact UI copy (FA / EN)

Verbatim strings from the Android resources. Use them on screen exactly as written.

## First-run intro

| Key | English | Persian |
| --- | --- | --- |
| `intro_title_1` | Reliable infrastructure, always-on access | پایداریِ اطمینان‌بخش |
| `intro_title_2` | Sustainable analytics for your business future | داده‌های دقیق |
| `intro_title_3` | Precise insights, in the blink of an eye | پردازش‌های سریع |
| `intro_start_button` | Get Started | شروع کنید |
| `intro_skip_button` | Skip | رد کنید |

English descriptions:

1. Experience uninterrupted analytics with our robust infrastructure
2. Track your growth, understand your audience, and make data-driven decisions for long-term success
3. Shahin provides the precise insights you need to optimize your strategy

Persian descriptions (verbatim):

1. با زیرساخت قدرتمند شاهین، در هرزمان به داده‌های خود دسترسی دارید و هیچ‌گاه از بینش‌های حیاتی در
   مورد عملکرد وب‌سایت تان جا نخواهید ماند
2. تحلیل دقیق عملکرد، شناسایی مخاطبان و بهره‌گیری از داده‌های قابل اعتماد، به شما کمک می‌کند تا برای
   آینده کسب‌وکارتان تصمیم‌های آگاهانه و اثربخش اتخاذ کنید
3. شاهین با ارائه سریع و دقیق اطلاعات کلیدی، فراید تصمیم‌گیری را برای شما ساده‌تر کرده و امکان بهینه
   سازی برنامه‌ها و استراتژی‌ها را فراهم می‌سازد

## Widget labels and states

| Key | English | Persian |
| --- | --- | --- |
| `widget_realtime` | Realtime | لحظه‌ای |
| `widget_yesterday` | Yesterday | دیروز |
| `widget_today` | Today | امروز |
| `widget_status_updating` | Updating… | در حال بروزرسانی… |
| `widget_status_signed_out` | Open the app to sign in | برای ورود، برنامه را باز کنید |
| `widget_status_session_expired` | Session expired — open the app | نشست منقضی شد — برنامه را باز کنید |
| `widget_status_no_sites` | No websites yet | هنوز وب‌سایتی اضافه نشده است |
| `widget_status_offline` | No internet connection | اتصال اینترنت برقرار نیست |
| `widget_status_error` | Couldn't load data | بارگیری داده‌ها ناموفق بود |
| `widget_status_updated` | Updated at %1$s | بروزرسانی در %1$s |

## Widget configuration

| Key | English | Persian |
| --- | --- | --- |
| `widget_setting` | Widget setting | تنظیمات ویجت |
| `widget_add` | Add widget | افزودن ویجت |
| `widget_unconfigured` | Not configured | تنظیم‌نشده |
| `widget_section_website` | Website | وب‌سایت |
| `widget_choose_website` | Choose website to show in widget: | وب‌سایتی را برای نمایش در ویجت انتخاب کنید: |
| `widget_theme` | Theme | پوسته |
| `widget_language` | Language | زبان |
| `widget_opacity` | Background opacity | میزان شفافیت پس‌زمینه |
| `system` | System | پیش‌فرض سیستم |
| `light` | Light | روشن |
| `dark` | Dark | تاریک |
| `persian` | Persian | فارسی |
| `english` | English | English |

> The issue-868 scenario uses these exact labels in this order: website → theme → language →
> background transparency. Keep them verbatim on screen.

## Status / errors

| Key | English | Persian |
| --- | --- | --- |
| `no_internet_desc` | You are not connected to the internet. Please check your internet connection. | شما به اینترنت متصل نیستید. لطفاً اتصال اینترنت خود را بررسی کنید. |
| `no_internet_button` | Retry | تلاش مجدد |
| `webview_outdated_title` | Update Android System WebView | به‌روزرسانی WebView سیستم |
| `webview_outdated_update` | Update | به‌روزرسانی |
| `webview_outdated_later` | Not now | بعداً |
| `billing_gateway_blocked` | Payments are not available in this version of the app. | پرداخت در این نسخه از برنامه در دسترس نیست. |

## Login

The login screen is the website's, not a native screen. Use the real dashboard/login screenshots;
the copy is the web app's email/mobile OTP flow. Do not invent a native login UI.

Source: `03-app/source/android/app/src/main/res/values/strings.xml` and `values-fa/strings.xml`.

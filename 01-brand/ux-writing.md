# Shahin UX Writing Guide

> **Source of Truth** for writing every in-product string in Shahin — from page title, filter, and tooltip to button, error, notification, and onboarding.
>
> This document complements [Brand-Book](./Brand-Book.md) (brand identity) and [Product-Personality-Guide](./Product-Personality-Guide.md) (mascot and marketing). Wherever we decide "what to write and how to write it" inside the product itself, this document governs.

**Status:** Version 1.0 — complete draft of Parts A, B, and C · Last updated: 1405/04/02

---

## Foundational decisions

These few decisions form the framework of the whole document and were agreed on before any section:

- **Co-equal bilingual:** every string in the product UI exists in both Persian and English, and both are first-class — not a literal translation, but a conceptual equivalent. This decision replaces the old "Persian-first / English only in parentheses" rule for the product UI.
- **One voice, shifting tone:** Shahin's voice is always professional, precise, and authoritative; only its tone shifts slightly depending on the state (good / bad / empty / warning / destructive news).
- **The mascot warmth boundary:** in every data, metric, and error context the authoritative, analytical voice governs; the mascot's warmth (and, if decided, the character itself) is allowed only in "soft moments": empty state, onboarding, and success/celebration moments. **No emoji in data contexts.**
- **This document is the SOT:** the `/ux-writing` command and the copy decisions of the services (Analytics and others) must reference this document rather than build a parallel source.

---

## Contents

**Part A — Foundations (rules every string observes)**
- A-1. Brand voice and the four writing laws
- A-2. Tone by state
- A-3. Bilingual rules
- A-4. Lexicon (say / don't say)
- A-5. Punctuation and typographic marks (bilingual)
- A-6. Microcopy mechanics (numbers, dates, units, direction)

**Part B — Element handbook (run every page through these)**
Pattern card for each element: function · writing rule · length budget · FA+EN example · common mistakes.
1. Page title and breadcrumb
2. Section / group heading
3. Filters and controls (date range, segment, metric chip, search)
4. KPI card title (+ delta/comparison microcopy)
5. Chart title, axis, and legend
6. Tooltip (ⓘ)
7. Table (column header, empty cell, total row, "Showing X of Y")
8. Button and CTA
9. Empty / error / blocked states
10. Notification / toast / inline alert
11. Confirmation dialog and destructive actions
12. Onboarding / first run
13. Form label, helper text, and validation messages

**Part C — Governance and repeatable flow**
- This document as the SOT and its relationship to the `/ux-writing` command
- UX writing checklist for every page (repeatable flow)
- How to publish changes (Doc-Sync)

---

## Part A — Foundations

This part is the set of rules that run beneath every product string — whether it's a page title or an error message. If these six rules are observed, every new page speaks "Shahin" from the very start and we no longer need to decide from scratch for each page.

### A-1. Brand voice and the four writing laws

Before any rule, we need to know "what kind of personality" Shahin is, because the tone of all copy comes from this one place.

Shahin's voice can be stated in one sentence: a masterful analyst who looks from above, translates technical complexity into a decision, and speaks with calm confidence. Neither a cold reporter nor a chatty friend.

This voice comes straight from the brand essence: looking from above and seeing the big picture, translating every number into the language of decisions, and a calm that comes from awareness. This voice is always constant; only its tone shifts slightly — we call this "one voice, shifting tone," which we unpack in A-2.

In practice, this voice turns into four laws, and every string must observe all four together:

**Decisiveness — speak with confidence.** Keep the sentence short and firm and state the number and its direction explicitly. Shahin doesn't guess, so hedging words are forbidden: «شاید» (“maybe”), «احتمالاً» (“probably”), «به نظر می‌رسد» (“it seems”).
- Instead of «به نظر می‌رسد سرعت کمی کم شده باشد» write «سرعت بارگذاری ۱۸٪ کاهش یافت».
- English: ❌ “It seems load time may have dropped a bit.” ✅ “Load time dropped 18%.”

**Brevity — don't waste the manager's time.** Go straight to the point and cut the preamble, filler, and the extra auxiliary verb. Titles should be telegraphic and explanations one or two sentences.
- Instead of «در این بخش می‌توانید آمار بازدید صفحات را مشاهده نمایید» just write «بازدید صفحات».
- English: ❌ “In this section you can view the statistics related to your page views.” ✅ “Page views.”

**Smart warmth — be warm, but not cutesy.** A faint analytical smile is allowed, but not giddiness or too much joking. Emoji are forbidden in data contexts.
- ❌ «ایول! بازدیدت ترکوند 🎉» ✅ «بازدید این هفته رکورد زد — ۲۳٪ بالاتر از بیشینهٔ قبلی.»
- English: ❌ “Awesome! Your views are on fire 🎉” ✅ “Views hit a new high — 23% above the previous peak.”

**Clarity — translate the technical into a decision.** Never bring a bare technical term without its business impact; if the term is unavoidable, state its effect in the same sentence.
- ❌ «TTFB بالاست.» ✅ «زمان پاسخ سرور بالاست؛ کاربر پیش از دیدن صفحه منتظر می‌ماند.»
- English: ❌ “TTFB is high.” ✅ “Server response time is high — users wait before the page loads.”

And one simple test for any word we're unsure about — the brand filter: "Does this word help the user stay in command, or drown them in data?" If it drowns them, change it.

### A-2. Tone by state

The voice stays constant, but no one delivers good news the same way they deliver a warning. This section says how to tune the tone in each state without breaking the four laws of A-1.

The most important point of this section is how bad news is told. Shahin has promised to leave no "blind spot," so it hides nothing; but its job is to reassure, so it also overstates nothing. The formula for every piece of bad news is these three steps: **first the explicit fact, then the real context, then the path to control.** This is exactly the conversion of "anxiety" into "command."

Now the eight states and the tone of each:

- **Good news.** Acknowledge calmly, don't celebrate. «بازدید این هفته رکورد زد — ۲۳٪ بالاتر از بیشینهٔ قبلی.» / “Views hit a new high — 23% above the previous peak.” — no exclamation mark and no emoji.
- **Routine report.** Just the fact, direct. «۱٬۲۴۰ نشست در ۷ روز گذشته.» / “1,240 sessions in the last 7 days.”
- **Warning.** Alert but calm; show the rock before impact. «نرخ خطای ۵xx دو برابر شد؛ پیش از افتِ دسترس‌پذیری بررسی کنید.» / “5xx errors doubled — check before availability drops.” — no «خطرناک» (“dangerous”) or «فاجعه» (“disaster”).
- **Bad news (the heart of this section).** The same fact + context + next step formula. «بازدید ارگانیک ۳۱٪ افت کرد. افت روی یک صفحه متمرکز است، نه کل سایت؛ صفحاتِ متأثر را ببینید.» / “Organic views dropped 31%. The decline is concentrated in one page, not site-wide — see the affected pages.” — don't blame, don't overstate, don't paper over.
- **Empty state.** A little warmer and more guiding; say why it's empty and what the next step is. «هنوز داده‌ای برای این بازه ثبت نشده. کد رهگیری را نصب کنید تا شاهین شروع به دیدن کند.» / “No data for this range yet. Install the tracking snippet and Shahin starts watching.”
- **Success.** Short and confident. «پروژه ساخته شد. شاهین از همین حالا داده جمع می‌کند.» / “Project created. Shahin is now collecting data.”
- **Destructive action.** Explicit and neutral; state the consequence clearly, neither soften nor frighten. «این پروژه و همهٔ داده‌هایش برای همیشه حذف می‌شوند. این کار بازگشت‌پذیر نیست.» / “This project and all its data will be permanently deleted. This can’t be undone.”
- **Processing.** Concise. «در حال آماده‌سازی گزارش…» / “Preparing your report…”

Note: empty state, success, and onboarding are the "soft moments" where a bit more warmth and even the mascot image are allowed — but still without emoji.

### A-3. Bilingual rules

Shahin is bilingual and both its languages are equal in value. "Co-equal bilingual" means every string is written and maintained in both languages from the start; the user sees one via the language switcher, not both at once. Neither language is a second-hand translation of the other.

A few rules preserve this parity:

- **Meaning-equivalent, not word-for-word.** English uses standard SaaS terminology and Persian is natural Persian; both convey one concept. «نرخ پرش» ↔ “Bounce rate”, not the literal ❌ «نرخ جهش» / ❌ “Jump rate”.
- **One concept, one word.** Each term has only one fixed equivalent per language (from the A-4 lexicon); we mustn't say «نشست» (“session”) in one place and something else elsewhere.
- **Where English stays.** An established technical term with no accepted Persian equivalent stays in English (UTM, API, SDK, Core Web Vitals); but wherever a good Persian equivalent exists, we write it in Persian. Don't coin an artificial, unclear equivalent.
- **Mirrored layout.** Persian fully right-to-left (sidebar on the right), English fully left-to-right. Components must be flexible so they don't break when the language switches; keep the English version short.
- **A Persian line starts with a Persian word.** In Persian text no line or bullet should start with an English token or a number. ❌ «UTM کمپین‌ها» ✅ «کمپین‌های UTM» (both mean “UTM campaigns”).
- **Consistent address.** Persian uses the polite, direct second person («بررسی کنید», “check”), English uses “you” and the imperative (“Check…”). The tone of the eight states in A-2 must be identical in both languages.
- **Each language's native calendar.** Persian uses the Jalali calendar («۱۴۰۴/۰۴/۰۲»), English the Gregorian (“2025-06-23”). Number and mark details are in A-5 and A-6.

### A-4. Lexicon (say / don't say)

This lexicon is the heart of the product's consistency: as long as everyone uses one word for one concept, the product feels unified. Each term has one fixed Persian equivalent and one fixed English one. The list is living; every new concept is recorded here before it's used on a page. The canonical source for module and service names is the nav component (`assets/shahin-nav.js`).

**Core metrics**
- نشست‌ها ↔ Sessions
- بازدید صفحه ↔ Pageviews
- کاربران ↔ Users
- نرخ پرش ↔ Bounce rate
- نرخ تعامل ↔ Engagement rate
- میانگین زمان حضور ↔ Avg session duration — *session-level*
- میانگین زمان روی صفحه ↔ Avg time on page — *page-level*
- سهم کاربران جدید ↔ New users share
- کاربران بازگشتی ↔ Returning users

Don't mix the two time metrics: «میانگین زمان حضور» is session-level and «میانگین زمان روی صفحه» is page-level; wherever there's a risk of confusion, clarify it in the same sentence with «؛».

**Dimensions and entities**
- صفحه‌ها ↔ Pages
- برچسب‌ها ↔ Tags (never «موضوعات», “Topics”)
- ارجاع‌دهنده‌ها ↔ Referrers — sub-tabs: کانال‌ها ↔ Channels · منابع ↔ Sources · دامنه‌ها ↔ Domains
- کمپین‌ها (UTM) ↔ Campaigns (UTM)
- دستگاه و فناوری ↔ Device & technology (the term User Agent only in the bot badge tooltip)
- ترافیک ربات‌ها ↔ Bot traffic

**Events (data-collection page)**
- ایونت‌ها ↔ Events — the canonical page name and the menu row under «پروژه‌ها» (“Projects”); **never «Lexicon» as a label** (it's Mixpanel's proper name, not an industry term; Amplitude has “Data → Events” and GA4 “Admin → Data display → Events”). The dictionary metaphor stays in that title's tooltip.
- مسیرِ تحویلِ ایونت ↔ Delivery route — two values: «خودکار» ↔ “Automatic” · «با کد» ↔ “In code” (never «کددار», roughly “coded” — an artificial coinage)
- وضعیتِ ایونت ↔ Event status — four values: «منتظر کد شما» ↔ “Waiting on your code” · «منتظر اولین داده» ↔ “Awaiting first data” · «در حال دریافت» ↔ “Collecting” · «بدون دادهٔ اخیر» ↔ “No recent data”
- ثبت پیاده‌سازی ↔ Mark as implemented — the per-event handshake button (never «پیاده‌سازی کردم», “I implemented it” — it would be the only first-person string of the panel and contradicts the second-person address of A-3)
- وضعیت جمع‌آوری ↔ Collection status — the rail at the top of the page

**Shared UI controls and elements**
- بازهٔ زمانی ↔ Date range
- مقایسه با دورهٔ قبل ↔ Compare to previous
- سهم از کل ↔ Share of total
- فیلترها ↔ Filters
- ستون‌ها ↔ Columns
- جستجو ↔ Search

**Modules and services (canonical — from nav)**

Services:
- آنالیتیکس ↔ Analytics
- ایونت‌ها ↔ Events
- کارایی ↔ Performance
- سئو ↔ SEO
- مدیریت پروژه ↔ Project management
- صورتحساب ↔ Billing
- پشتیبانی ↔ Support
- دیزاین سیستم ↔ Design System

Analytics sub-modules:
- تحلیل تخصصی ↔ Specialized Analysis — the group of topical overviews (ecommerce, media, exchange, video); **never «داشبورد کسب‌وکار» (“Business dashboard”)** — these are analytical dashboards and are not tied to the customer's business type (PM decision, 1405/05/24).
- شناخت مخاطب ↔ Audience (never “Audience Insight”)
- تحلیل بازاریابی ↔ Marketing Analytics — the group of traffic, campaign and app-acquisition dashboards plus the short-link and tracker-link tools (PM decision, 1405/08/27; replaced «تحلیل جذب» ↔ Acquisition)
- تعامل ↔ Engagement (sub-branches: تعامل — محتوا ↔ Engagement — Content · تعامل — رفتار ↔ Engagement — Behavior)
- نمایش ↔ Display

**The "don't say / say" list** — each line names the term to avoid first, then the term to use; never write the first one, always write the second:
- Don't say «کاربران یکتا», say «کاربران» · Don't say “Unique Users”, say “Users”
- Don't say «موضوعات», say «برچسب‌ها» · Don't say “Topics”, say “Tags”
- Don't say «نرخ جهش» / “Jump rate”, say «نرخ پرش» / “Bounce rate”
- Don't say «بازدیدکننده» (instead of «کاربر»), say «کاربر» / «کاربران» · Don't say “Visitor”, say “User” / “Users”
- Don't say “Audience Insight”, say “Audience”
- Don't say «Lexicon» (as a menu label or page title), say «ایونت‌ها» / “Events”
- Don't say «کددار», say «با کد» / “In code”
- Don't say «رویداد», say «ایونت» (two Persian words for “event”; use the loanword) — one concept, one word (A-3)
- Don't say «داشبورد کسب‌وکار», say «تحلیل تخصصی» / “Specialized Analysis”
- Don't say «منابع ورود ترافیک» (“Traffic sources”), say «ارجاع‌دهنده‌ها» (Referrers) — *needs a sync in the Analytics docs so it aligns with nav.*

### A-5. Punctuation and typographic marks

Punctuation is the thing that, if left undefined, sends every page to its writer's taste and destroys consistency. This section separates the rules of the two languages.

> An honest note on sources: the Academy of Persian Language's "Persian orthography" covers only spelling, the **half-space (ZWNJ)**, hamza, and the ezafe kasra, and is silent on punctuation marks (comma, period, etc.). So the half-space rules below come straight from the Academy, but the punctuation rules come from the Persian editing tradition (Samiei Gilani and editorial sources). The English rules come from the Material, Microsoft, Apple, and Mailchimp content guides.

**In Persian**

The half-space is our most important and most mandatory Persian rule (Academy-documented). Places that definitely need a half-space:
- «می‌/نمی‌»: ✅ می‌رود، نمی‌خواهد (“goes,” “doesn't want”) (not «میرود», not «می رود»).
- «‌تر/‌ترین»: ✅ بزرگ‌تر، سریع‌ترین (“bigger,” “fastest”) — with the Academy's joined exceptions: بهتر، مهتر، کهتر، **بیشتر، کمتر** (“better,” “greater,” “lesser,” **“more,” “less”**).
- plural «‌ها»: in the UI, default to the half-space, since most words are long or end in «ه». ✅ صفحه‌ها، گزارش‌ها، نشست‌ها (“pages,” “reports,” “sessions”).
- «‌ای/‌ام/‌اش» and the indefinite yā: ✅ پروژه‌ای، داده‌ای، خانه‌ام (“a project,” “any data,” “my home”).
- «بی‌» and compounds: ✅ بی‌داده، کم‌مصرف، آیین‌نامه، علاقه‌مند (“data-less,” “low-consumption,” “regulation,” “interested”) (not «علاقمند»).

And the punctuation marks:
- **The comma «،»** (not the Latin comma) is for a short pause and for joining coordinate items: «نشست‌ها، کاربران و بازدید صفحه» (“sessions, users and pageviews”). Avoid overuse — don't put a comma after «و»، «یا»، «که» (“and,” “or,” “that”) or prepositions.
- **The semicolon «؛»** is a longer pause than the comma, suited to an explanatory/causal clause: «نرخِ پاسخِ سرور بالاست؛ کاربر پیش از دیدنِ صفحه منتظر می‌ماند» (“Server response time is high; the user waits before seeing the page”). The same mark is used in tooltips to remove ambiguity.
- **The period «.»** comes only at the end of a complete sentence; a title and a short label take no period. ✅ «بازدید صفحات» (“Page views,” no period) · ✅ «داده‌ای برای این بازه ثبت نشده است.» (“No data has been recorded for this range.” — a complete sentence).
- **The question mark «؟»** (not the Latin `?`) only for a direct question.
- **Use the Persian guillemets «« »»**, not `" "` and not `“ ”`.
- **Spacing:** «،؛.؟» with no space before and one space after, attached to the preceding word; guillemets and parentheses have the space on the outside and none on the inside.

**In English**
- **Sentence case** for all titles, buttons, labels, and menu items. ✅ “Add to cart” ❌ “Add To Cart”.
- **A period** doesn't go on fragments and buttons; only on helper text and an error that is a complete sentence. ✅ “Save” · ✅ “We couldn’t save your changes. Try again.”
- We use the **serial (Oxford) comma**. ✅ “sessions, users, and page views”.
- **A colon** doesn't go on a standalone field label, only for an inline value. ✅ “Email address” · ✅ “Status: Active”.
- **The exclamation mark** very rarely and never in an error/warning; **&** only inside a real name/brand, otherwise “and”.
- **Em dash “—”** without spaces; **ellipsis “…”** as a single character, on a control that opens more input (“Save as…”) and dropped in running text.

**Shared decisions**
- **A numeric/date range** always with an en dash «–» and no spaces, in both languages. ✅ “10–20” · «۱۴۰۴–۱۴۰۵».
- **English quotation** in display text with curly quotes «“ ”» and in code with straight ones; comma/period inside the quotes (Apple/Google style). In Persian still «« »».

### A-6. Microcopy mechanics — numbers, dates, and units

In an analytics product, numbers are everywhere. If numbers are written without rules, the very sense of "engineering precision" the Shahin brand is built on falls apart. This section says exactly how to write numbers, dates, and units in both languages so they stay consistent everywhere.

**Digits, in each language's own script.** In Persian all numbers are written with Persian digits («۱۴۰۴») and in English with Latin ones («1404»). In wireframes this is done automatically with `toLocaleString('fa-IR')` so it isn't switched by hand.

**Separators are native too.** Persian uses «٬» for thousands and «٫» for decimals («۱٬۲۴۰» and «۳٫۵»), English uses «,» and «.» (“1,240” and “3.5”). Never use one language's separator in the other language.

**A number is always read left-to-right,** even when it sits inside a right-to-left Persian sentence. This behavior is correct and must not be tampered with.

**Under ten with a digit too.** In everyday text we sometimes write small numbers in words, but in the product UI we always write a digit — because a digit scans faster and gives the sense of precise data. So «۳ صفحه» (“3 pages”), not «سه صفحه» (“three pages”).

**A unit, with one space.** We put one space between a number and its unit («۶۴ گیگابایت» / “64 GB”), except for ٪, $, and ° which attach («۶۵٪» / “65%”).

**Percent and large numbers.** Percent is «٪» in Persian and «%» in English, both attached and without a space. Large numbers are summarized with a word in Persian («۱٫۲ میلیون») and with an abbreviation in English (“1.2M”).

**Date and time.** Persian shows the Jalali calendar in the format «۱۴۰۴/۰۴/۰۲» and English a readable date as “Jun 23, 2025” (the ISO format “2025-06-23” only for export and timestamps). Time is 24-hour in both languages («۱۴:۳۰» / “14:30”) so it stays fit for precise analysis.

**Time range and the empty cell.** Ranges are written with an en dash and no spaces («۱۴۰۴/۰۴/۰۱–۱۴۰۴/۰۴/۰۷»), and every cell without data in tables is filled with a «—» (details in B-7).

---

## Part B — Element handbook

This part is exactly what shortens the work of every future page. Instead of deciding from scratch, for each type of element that appears on a page we have a "card": what its function is, its writing rule, how short it must be, one bilingual example, and the mistake that happens a lot. When we build a new page, we just list its elements and apply the matching card.

### B-1. Page title and breadcrumb
The title's job is to say at a glance "where you are and what this page measures"; the breadcrumb shows the way back.
- **Rule:** the title is exactly the canonical page name from the lexicon, without a verb or explanation. The breadcrumb goes from service to sub-module to page, with the same canonical names. The Persian line starts with a Persian word.
- **Length budget:** title 1 to 3 words; breadcrumb at most 3 levels.
- **Example:** «ارجاع‌دهنده‌ها» / “Referrers” — breadcrumb: «آنالیتیکس ← تحلیل بازاریابی ← ارجاع‌دهنده‌ها» / “Analytics → Marketing Analytics → Referrers”.
- **Common mistake:** a descriptive or English-initial title («UTM کمپین‌ها», “UTM campaigns” starting with the English token), or putting a period at the end of the title.

### B-2. Section / group heading
A heading gives meaning to an area of the page so the user understands what this block shows.
- **Rule:** noun-like and short; say what the section shows, not how. In English sentence case and no period.
- **Length budget:** 1 to 4 words.
- **Example:** «روند زمانی» / “Trend over time” · «نبض کمپین‌ها» / “Campaign pulse”.
- **Common mistake:** a long sentence-like or question heading instead of a short label.

### B-3. Filters and controls
These are the user's tools for narrowing and rearranging data: date range, segment, metric chip, and search.
- **Rule:** each control's label is the dimension's name from the lexicon, without a colon. The search placeholder is short and verb-led. An applied filter chip has the «dimension: value» format. The «بازنشانی» button is shown only when the value differs from the default.
- **Length budget:** label 1 to 2 words; placeholder at most 4 words.
- **Example:** label «بازهٔ زمانی» / “Date range” · placeholder «جستجوی صفحه…» / “Search pages…” · chip «دستگاه: موبایل» / “Device: Mobile” · «بازنشانی» / “Reset”.
- **Common mistake:** the generic placeholder «انتخاب کنید…» (“Select…”), a colon on the label, or long text inside the control.

### B-4. KPI card title (and delta microcopy)
Each KPI card must convey one key number in three seconds, and the delta states the direction of its change.
- **Rule:** the title is the metric's name from the lexicon, verb-free. The delta comes with a sign, a percentage, and the comparison reference, and the number itself conveys the judgment — don't add an evaluative word like «بد» (“bad”) (tone per A-2: good news calm, bad news without anxiety). Each card's explanatory tooltip is in B-6.
- **Length budget:** title 1 to 3 words; delta a short phrase.
- **Example:** «نرخ پرش» / “Bounce rate” + «↑ ۳٪ نسبت به دورهٔ قبل» / “↑ 3% vs. previous”.
- **Common mistake:** a verbal judgment in the delta, the wrong number separator, or a long descriptive title.

### B-5. Chart title, axis, and legend
A chart should be understood without reading much text; the title says what is against what.
- **Rule:** the chart title is a short noun (the metric from the lexicon), the axis label is a unit not a full sentence, and the legend comes from the canonical series/metric names. The axis unit sits once beside the axis, not on every point.
- **Length budget:** title 1 to 4 words; axis label 1 to 2 words.
- **Example:** «نشست‌ها در طول زمان» / “Sessions over time” — vertical axis «نشست‌ها» (“Sessions”), horizontal axis «تاریخ» (“Date”), legend «موبایل / دسکتاپ» / “Mobile / Desktop”.
- **Common mistake:** repeating the unit on every tick, or an ambiguous legend like «سری ۱» (“Series 1”).
- **Canonical name — comparison chart:** the chart box that stays in sync with the table and draws the rows marked «رسم» (“Plot”) (with a trend/distribution switch) is named «نمودار مقایسه» / “Comparison chart” on every page. This box's title is function-based, not content-based; «X برتر» (“Top X”) or «توزیع و روند» (“Distribution and trend”) as a title is forbidden, because the chart's content is determined by the user's choice and may not be the "top ones" at all (PM decision, 2026-07-04; aligned with the GA4/Matomo convention that names this chart by the user's action).

### B-6. Tooltip (ⓘ)
A tooltip defines the concept of a metric or element so the user isn't intimidated by the number. (How the tooltip opens is a Design System decision; here we only talk about its content.)
- **Rule:** bilingual and definitional only — one to two Persian sentences (a definition, and if needed one reading note with «؛») and the professional English equivalent that is conceptually equivalent, not a literal translation. A "what should I do" recommendation and thresholds don't go in the tooltip; their place is the page prose/PRD. Every KPI card, every chart title, and every side-panel section has a tooltip; the page header is the exception.
- **Length budget:** two short paragraphs (one to two sentences per language).
- **Example:** Persian «تعداد برچسب‌های یکتایی که در بازهٔ انتخابی حداقل یک بازدید داشته‌اند؛ شاخصی برای تنوعِ موضوعیِ محتوای فعال.» / English “The number of unique tags with at least one pageview in the selected range; a measure of the active content’s thematic diversity.”
- **Common mistake:** a data-less formula, or cramming an action recommendation into the definition.

### B-7. Table (column header, empty cell, total row, counter)
A table gives row-by-row detail and must scan fast.
- **Rule:** the column header is the canonical metric or dimension name, short and verb-free, in English sentence case. A cell without data is filled with «—», neither empty nor a misleading zero. The total row has the label «کل» / “Total”. The counter at the bottom has the format «نمایش ۱–۲۵ از ۳٬۲۰۰» / “Showing 1–25 of 3,200” (range with an en dash). Numbers per A-6.
- **Length budget:** column header 1 to 3 words.
- **Example:** headers «صفحه / بازدید صفحه / نرخ پرش» / “Page / Pageviews / Bounce rate”; counter «نمایش ۱–۲۵ از ۳٬۲۰۰».
- **Common mistake:** a truly empty cell, a long descriptive header, or a zero instead of «—».

### B-8. Button and CTA
A button starts an action; its text should say what happens.
- **Rule:** a short action-led verb, in English sentence case and no period. The primary button names the outcome, not «تأیید» (“Confirm”); the destructive button names the real action («حذف پروژه», “Delete project”); the cancel button is neutral.
- **Length budget:** 1 to 3 words.
- **Example:** «ساخت پروژه» / “Create project” · «حذف پروژه» / “Delete project” · «انصراف» / “Cancel”.
- **Common mistake:** the generic «تأیید / OK», «اینجا کلیک کنید» (“Click here”), or long text.

### B-9. Empty / error / blocked states
When there's no data, an error has occurred, or there's no access, the user must not be left confused.
- **Rule:** the global convention = image + title + description + CTA (conditional). The title is short and calm, the description states the cause and the next step, and the CTA is the way to fix the problem. The tone comes from A-2 (a soft moment; warmth yes, emoji no). The "role has no access" state has no CTA. The exact copy of the four scenarios (no project / no config / no role access / plan not supported) comes from the canonical source of UI states and must be identical to it.
- **Length budget:** title 2 to 5 words; description one to two sentences.
- **Example:** «هنوز داده‌ای نیست — کد رهگیری را نصب کنید تا شاهین شروع کند.» + CTA «راهنمای نصب» / “No data yet — install the tracking snippet to begin.” + “Setup guide”.
- **Common mistake:** the dry «داده‌ای یافت نشد» (“No data found”) message with no cause and no next step, or putting a CTA on the "role has no access" state.

### B-10. Notification / toast / inline alert
These are the short feedback of an event: success, info, warning, or error.
- **Rule:** one sentence, outcome-led; tone per the state in A-2. The error message says what happened and what to do, without an exclamation mark and without a blaming tone. A success toast is short and has no CTA unless a real action is needed.
- **Length budget:** one sentence.
- **Example:** success «تغییرات ذخیره شد.» / “Changes saved.” — error «ذخیره نشد. دوباره تلاش کنید.» / “Couldn’t save. Try again.”
- **Common mistake:** showing a raw error code, a reproachful tone, or an over-long toast.

### B-11. Confirmation dialog and destructive actions
Before an important or irreversible action, we get the user's confirmation.
- **Rule:** the title is a direct question or a clear statement; the body states the real consequence clearly (per A-2: neither soft nor frightening); the confirm button names the real action, not «بله» (“Yes”). For a destructive action, the destructive button sits next to «انصراف» (“Cancel”).
- **Length budget:** title 3 to 6 words; body one to two sentences.
- **Example:** title «حذفِ این پروژه؟» / “Delete this project?” — body «این پروژه و همهٔ داده‌هایش برای همیشه حذف می‌شوند. این کار بازگشت‌پذیر نیست.» / “This project and all its data will be permanently deleted. This can’t be undone.” — buttons «حذف پروژه» / “Delete project” and «انصراف» / “Cancel”.
- **Common mistake:** a «بله / خیر» (“Yes / No”) button, hiding the consequence, or an exaggerated tone.

### B-12. Onboarding / first run
This is the user's first encounter; it must open the path and be a bit warm (a soft moment).
- **Rule:** more warmth and even the mascot image are allowed, but still emoji-free and short. Each step has one clear action and the emphasis is on value, not on a feature list. Tone per A-2.
- **Length budget:** short title; description one to two sentences; steps verb-led.
- **Example:** «به شاهین خوش آمدید — بیایید چشمِ پلتفرم‌تان را باز کنیم.» + step «۱) کدِ رهگیری را نصب کنید» / “Welcome to Shahin — let’s open your platform’s eye.” + “1) Install the tracking snippet”.
- **Common mistake:** pompous marketing copy, vague steps, or being cutesy.

### B-13. Form label, helper text, and validation messages
A form must say what it wants and, on error, how to fix it.
- **Rule:** the label is a short noun and takes no colon. The helper text under the field is one helping sentence (a complete sentence → a period). The validation message says what's wrong and how to fix it, in a neutral not blaming tone. The placeholder is a place for an example, not a replacement for the label.
- **Length budget:** label 1 to 3 words; helper and error one sentence.
- **Example:** label «نام پروژه» / “Project name” — helper «این نام در داشبورد دیده می‌شود.» / “This name appears in your dashboard.” — error «نام پروژه را وارد کنید.» / “Enter a project name.”
- **Common mistake:** the vague «ورودی نامعتبر» (“Invalid input”) error, putting the label inside the placeholder, or a reproachful tone.

---

## Part C — Governance and repeatable flow

This part says how the document stays alive and how we use it so it truly shortens the work of every page. And one underlying rule that overshadows everything: **the UX writing of no dashboard, page, feature, or service proceeds without research and benchmarking of modern reference tools** — so we always move by the current industry standard, not by taste.

### C-1. This document as the single source of truth
This document is the reference for UX writing principles. The `/ux-writing` command is the execution process and must reference this document rather than build a parallel source. The copy decisions of the services (Analytics and the rest) are also aligned with this document; wherever there's a conflict, this document governs.

### C-2. UX writing checklist for every new page
For every page we build or edit, we follow this same path:
1. **Research and benchmark (first of all).** See what modern reference tools call this section and how they explain it — at least Mixpanel, Amplitude, and GA4, plus the specialized tool of that domain (e.g. Mux or Conviva for video, Chartbeat for news). The output of this step is the name and "best practice" for each element.
2. List the page's elements (from Part B).
3. For each element, apply the matching card from Part B.
4. Take the words from the A-4 lexicon — don't coin a new word; if the benchmark gave a better word, first add it to the lexicon.
5. Match each string's tone to its state (A-2).
6. Apply the punctuation and the number/date mechanics (A-5 and A-6).
7. Write both languages and check the parity and the Persian line start (A-3).
8. Apply it in the wireframe first and review with the PM; after approval, sync the PRD.

### C-3. Publishing changes (Doc-Sync)
This document is living. Every word or rule change is recorded here first, then synced into the dependent pages and docs; the list of changes is always given first and edits are made with the PM's approval. The current open item: «منابع ورود ترافیک» (“Traffic sources”) must change to «ارجاع‌دهنده‌ها (Referrers)» in the Analytics docs so it becomes one with nav and this lexicon.

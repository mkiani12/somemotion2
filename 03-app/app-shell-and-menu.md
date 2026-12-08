# App shell and menu

The live Shahin dashboard uses the **unified rail + panel** sidebar (the “One unified menu” release),
not the legacy flat drawer. This file is the structure and label source for the video and the
visual mocks in `menu-redesign/`.

- Live components: `apps/front-cp/app/components/layout/Header.vue`,
  `HeaderContent.vue`, `sidebar/index.vue`, `sidebar/Rail.vue`, `sidebar/Panel.vue`,
  `sidebar/NavigationList.vue`, `sidebar/NavigationItem.vue`.
- Menu model: `apps/front-cp/app/composables/useSidebarModules.ts` and `sidebarItem.ts`.
- Labels: `apps/front-cp/app/locales/{en,fa}/index.ts` (`sidebar`, `userMenu`, `projects`).
- Approved visual mock: `menu-redesign/mobile-b-drawer.html` (variant B — hamburger opens the whole
  two-tier drawer), `menu-redesign/shahin-final.html` (responsive base), `menu-redesign/components.html`
  (engineering spec).

## 1. Native app shell (outside the WebView)

| Element | What it is |
| --- | --- |
| Status-bar ribbon | Native spacer matched to the site theme (light/dark). |
| WebView | Full-screen dashboard at `https://my.shahin.live`; the menu and pages below are inside it. |
| Widget button | Floating shortcut to the native widget settings screen. |
| Language dropdown | Native FA/EN switch; keeps the site locale in sync. |
| First-run intro | Three slides, skip/start; shown once. |
| Error overlays | No-internet and outdated-WebView states. |

The app is a companion: it requires a Shahin account and shows the web dashboard. It has no native
session replay, notifications or in-app purchases.

## 2. Dashboard shell (inside the WebView)

### Header (52 px)

- Hamburger/menu toggle (start side) — opens the drawer on mobile/tablet.
- Current project name.
- Online-users indicator (live count, with a pulse dot).
- Search dialog (⌘K) for pages.
- Help center.
- Divider, then the user menu (language, theme, what's new, account).

### Sidebar (rail + panel)

| Part | Contents |
| --- | --- |
| **Rail (104 px)** | Logomark (28 px), project avatar/switcher, one button per module (Analytics, Performance, SEO, Projects, Billing, Admin, Support), collapse button (desktop only). Support is pinned to the bottom. |
| **Panel** | Project selector (“انتخاب پروژه‌ها…” / “Select projects…”) + add-project icon button; the module’s items; a usage/plan block at the bottom. |

- **Desktop (≥1100 px):** rail + panel are permanent; the rail can collapse.
- **Tablet (768–1099 px):** rail stays; the panel becomes an overlay that slides in.
- **Mobile (≤767 px):** the hamburger opens the whole drawer — rail + panel together, 321–350 px
  wide — over the content with a scrim and scroll lock. The rail is 96 px; the panel takes the
  rest. Picking a module shows its panel; picking a page closes the drawer.
- **RTL:** the drawer sits on the right; the header and item text mirror. The live app is FA/RTL
  by default; the approved mock is English/LTR (see the note in `menu-redesign/README.md`).

## 3. Rail modules (real order)

| Module | FA | EN | Panel header |
| --- | --- | --- | --- |
| Analytics | آنالیتیکس | Analytics | Analytics |
| Performance | عملکرد | Performance | Performance |
| SEO | سئو | SEO | Search Console |
| Projects | پروژه‌ها | Projects | Project Management |
| Billing | صورتحساب | Billing | Billing — **hidden in Bazaar/Myket store builds** |
| Admin | ادمین | Admin | Admin — **super admin only** |
| Support | پشتیبانی | Support | Support |

A module is hidden when it has no visible items (billing in store builds, admin for non-super-admins,
or a module whose feature flags are all off).

## 4. Panel items

Routes are shown without the `/fa/` or `/en/` locale prefix. Flags/plan locks are in parentheses.

### Analytics

| FA | EN | Route | Notes |
| --- | --- | --- | --- |
| نمای کلی | Overview | `/analytics/overview` | |
| آمار لحظه‌ای | Realtime Statistic | `/analytics/realtime` | |
| بینش مخاطب | Audience Insight | — | Group |
| ↳ دستگاه و فناوری | Device & Technology | `/analytics/audience/device-technology` | `FF_UA_DASHBOARD` |
| تحلیل جذب | Acquisition Analysis | — | Group |
| ↳ جذب ترافیک | Traffic Acquisition | `/analytics/acquisition/traffic-acquisition` | `FF_REFERRER_DASHBOARD` |
| ↳ کمپین‌ها | Campaigns | `/analytics/acquisition/campaigns` | `FF_UTM_DASHBOARD` |
| تعامل | Engagement | — | Group |
| ↳ صفحات | Pages | `/analytics/engagement/pages` | `FF_ENGAGEMENT` + `FF_PAGES_DASHBOARD` |
| ↳ برچسب‌ها | Tags | `/analytics/engagement/tags` | `FF_ENGAGEMENT` + `FF_TAGS_DASHBOARD` |
| ↳ الگوهای فعالیت | Activity Patterns | `/analytics/engagement/user-activity-pattern` | `FF_ENGAGEMENT` + `FF_ACTIVITY_PATTERN` |
| ↳ سفر کاربر | User Journey | `/analytics/engagement/user-journey` | `FF_USER_JOURNEY`; plan lock |
| ↳ بازپخش نشست | Session Replay | `/analytics/engagement/session-replay` | `FF_SESSION_RECORDING` (+ client flag); plan lock |
| تحلیل تخصصی | Specialized Analysis | — | Group |
| ↳ نمای صرافی | Exchange Overview | `/analytics/exchange` | `FF_EXCHANGE_DASHBOARD` |
| ↳ فروشگاهی | E-commerce | `/analytics/ecommerce` | `FF_ECOMMERCE_DASHBOARD` |
| ↳ ویدیو | Video | `/analytics/video` | `FF_VIDEO_DASHBOARD`; hot dot |
| حالت کیوسک | Kiosk Mode | `/analytics/kiosk-mode` | |

### Performance

| FA | EN | Route | Notes |
| --- | --- | --- | --- |
| شاخص حیاتی وب | Core Web Vitals | `/performance/core-web-vitals` | Plan lock (`maxCWVUrls`) |
| زیرساخت و شبکه | Infrastructure & Network | `/performance/infrastructure-network` | `FF_INFRA_NETWORK` |
| رندر و تعامل | Render & Interaction | `/performance/render-interaction` | `FF_RENDER_INTERACTION` |

### SEO (rail label) / Search Console (panel header)

| FA | EN | Route | Notes |
| --- | --- | --- | --- |
| نتایج جستجو | Search Result | `/search-console/search-result` | GSC/plan lock |
| دیسکاور | Discover | `/search-console/discover` | GSC/plan lock |
| تحلیل ساختار سایت | Site Structure Analytics | `/seo/site-structure-analytics` | `FF_SITE_STRUCTURE`; GSC lock |
| چرخه عمر محتوا | Content Lifecycle | `/seo/content-lifecycle` | `FF_CONTENT_LIFECYCLE`; GSC lock |
| صف اقدام | Action Queue | `/seo/action-queue` | `FF_ACTION_QUEUE`; GSC lock |

### Projects (panel header: Project Management)

| FA | EN | Route | Notes |
| --- | --- | --- | --- |
| تنظیمات پروژه | Project Settings | `/projects/setting` | |
| اعضا و دسترسی | Member and Access | `/projects/setting/members` | |
| جمع‌آوری داده | Data Collection | — | Group |
| ↳ داشبوردهای آماده | Ready-made dashboards | `/projects/data-collection/ready-made-dashboards` | `FF_READY_MADE_DASHBOARDS` |
| لیست پروژه‌ها | Project List | `/projects` | |

### Billing (hidden in Bazaar/Myket store builds)

| FA | EN | Route |
| --- | --- | --- |
| اشتراک | Subscription | `/billing/subscription` |
| لیست تراکنش‌ها | Transaction List | `/billing/transactions` |
| لیست فاکتورها | Invoice List | `/billing/invoices` |

### Support

| FA | EN | Route |
| --- | --- | --- |
| تیکت‌ها | Tickets | `/support` |

### Admin (super admin only)

Users (`/user`), Project List (`/projects`), Invoices (`/billing/invoices`), Transactions
(`/billing/transactions`), Plans & Types (`/admin/types`), Script Config (`/admin/script-config`),
Announcements (`/admin/announcements`), Audit Log (`/admin/audit-log`), Components Gallery
(`/admin/lab`, `FF_LAB`). The normal app menu never shows this module.

## 5. Top bar labels

| FA | EN |
| --- | --- |
| منو | Menu |
| جستجو در شاهین… | Search Shahin… |
| انتخاب پروژه‌ها… | Select projects… |
| اضافه کردن پروژه | Add Project |
| زبان | Language |
| تم | Theme |
| تغییرات جدید | What's New |
| مرکز راهنما | Help Center |
| پشتیبانی | Support |

## 6. What the video should show (issue 868, step 2)

- Open the hamburger; the drawer shows the **rail + panel** together.
- The rail is the proof that “the full panel is in the app”: Analytics, Performance, SEO, Projects,
  Support (and Billing only in the direct build, Admin only for super admins).
- The panel shows the active module’s items. To show “every service and dashboard”, switch across
  the rail modules (Analytics → Performance → SEO → Projects) while scrolling each panel.
- **Bazaar build:** billing is hidden. Do not show a billing module or a price.
- **Do not invent items.** Use the table above or the real recording.
- Use a **demo/internal project**; no real customer domain or phone number.
- The approved mock (`menu-redesign/mobile-b-drawer.html`) is a design reference; the video must
  use a real screen recording of the app.

## 7. Visual mocks

Open `menu-redesign/mobile-b-drawer.html` for the approved mobile drawer, and
`menu-redesign/shahin-final.html` for the responsive desktop/tablet base. They are English/LTR
design handoffs; the live app is FA/EN and RTL. Project names in the mocks are synthetic
(`Example Site`, `Example Shop`, `Example News`, `Example Blog`); no customer data is included.

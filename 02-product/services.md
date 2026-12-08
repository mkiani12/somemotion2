
## **Analytics Service**

**Sub-dashboards:**

1. Realtime Statistics Dashboard (Realtime)  
2. Visit Statistics Dashboard (Historical/Visit)

1\. Realtime Statistics Dashboard  
Overview

* **Purpose and use:** shows live statistics on visitors and current site activity, for instant, real-time monitoring.  
* **Value proposition:**

**Live monitoring:** see website activity as it happens.

**Fast reaction:** the ability to respond quickly to sudden traffic changes.

**Instant insight:** an in-the-moment understanding of site performance.

**Traffic peak detection:** quickly identify sudden increases (spikes) in incoming traffic.

Core capabilities

1. **Daily summary cards:**

Today's stats: users, sessions, pageviews.

Comparison with yesterday: users, sessions and pageviews compared.

Visit comparison: shows the percentage change.

Update time: shows when the data was last updated.

2. **Realtime stats cards:**

Users: the number of currently active users.

Sessions: sessions in progress.

Pageviews: the number of pages being viewed right now.

3. **Realtime overview chart:**

Time range: the last 5, 10, 15 and 30 minutes.

Visualization: a bar chart with fixed time intervals.

Colors: blue for active users, green for pageviews.

4. **Traffic channels:**

Organic search: count and percentage.

Direct: direct visits.

Referral: external referrals.

Progress bar: shows the share of each channel.

5. **Top Pages:**

Page addresses: active URLs.

Visitor count: the number of people on each page.

Percentage: each page's share of total realtime traffic.

User Stories

* **As a marketing manager:** I want to see the number of live visitors so I can monitor campaign performance in real time.  
* **As a product manager:** I want to see active pages in real time so I understand which content is attracting users right now.  
* **As a technical manager:** I want to see sudden traffic spikes so I can scale up server resources if needed.

2\. Visit Statistics Dashboard  
Overview

* **Purpose and use:** shows historical visitor statistics and site performance data across different time ranges, to analyze trends and support strategic planning.  
* **Value proposition:**

**Historical analysis:** review long-term trends.

**Period comparison:** compare performance across different time ranges.

**Trend detection:** identify patterns in user behavior.

**Strategic planning:** a foundation for high-level decision-making.

**Performance insight:** understand which content and channels have performed best over time.

Core capabilities

1. **Date range picker:**  
   Today, yesterday, last 7 days, last 30 days, previous months, current month, and a custom range.  
2. **Key metric cards:**

   Users, sessions, pageviews and average pageviews per session.

3. **Traffic channels (historical):**

   Breakdown by organic search, direct, referral, organic social and email, with counts and percentages.

4. **Top pages (historical):**

   Persian page titles with visitor counts and their percentage share of the total.

User Stories

* **As a strategy manager:** I want to analyze traffic trends over months so I can plan future marketing campaigns.  
* **As a content manager:** I want to see which pages have had the best historical performance so I can optimize the content strategy.  
* **As an executive:** I want to compare the performance of different periods so I can measure growth and return on investment (ROI).

Data components shared by both dashboards

1\. Core Metrics

* Users  
* Sessions  
* Pageviews  
* Views per visit

2\. Traffic Analysis

* Referrers  
* Traffic channels (Organic, Direct, Referral, Social, Email)

3\. Content Analysis

* Top Pages  
* Top Tags

4\. Audience Analysis

* **Location analysis:** breakdown by country, city, and an interactive world map.  
* **User Agent analysis:** operating systems, browsers, device type and device brand.  
* **Bot traffic:** distinguishes bots from humans based on the User Agent signature; shows the bot share of traffic, the top bots, and the pages they target.

5\. Campaign Analysis

* UTM parameters: including Campaign, Source, Medium, Term, ID, Content.

Target Users

* **Primary:** digital marketing managers and content managers.  
* **Secondary:** site technical managers.  
* **Tertiary:** the support team.

Business Impact

* **Crisis management:** quickly identify problems.  
* **Content optimization:** adjust content based on real-time feedback.  
* **Fast decision-making:** immediate action based on real statistics.

Additional analytics dashboards and capabilities

Beyond the two main dashboards (Realtime and Visit), the Shahin Analytics service also offers a set of additional dashboards and capabilities:

> **Traffic quality principle:** all Shahin analytics dashboards are calculated "bot-free" by default, so the number the site owner sees is the human visitor count (in line with GA4, Plausible and Cloudflare). In each dashboard's filter panel, the "Include bots" option brings bots back, and the "Bot Traffic" dashboard shows transparently what share was removed.

* **Bot Traffic:** a dedicated view of the bots that are removed from the other dashboards — the bot share of raw traffic, a breakdown by type (search crawler, SEO tool, AI bot, unknown/suspicious), the top bots and the pages they target (full definition in `Analytics-Service/PRD-Dashboard-06-BotTraffic.md`).
* **Referrer:** analysis of where traffic comes from, the quality of each source, the growth or decline of channels, and a review of the risk of over-reliance on a single channel (Concentration Risk).
* **Retention Analysis:** measures the user return rate; shows what percentage of incoming users came back, and separates passing visitors from a genuine audience.
* **Session Replay:** records and replays users' real experience (built on rrweb) to understand exact user behavior and identify drop-off points, such as leaving a payment form. A plan-based service with a monthly recording quota, a defined retention period, and smart sampling of "important sessions" once the quota is exceeded (full definition in `Analytics-Service/PRD-Session-Replay-Analytics.md` and `Plan-&-Billing/Billing-System.md`).
* **User Activity Patterns:** a heatmap of the hours, days and months when users are most active, to find the best time to publish content and run campaigns.
* **Shahin Public Dashboard:** a public page, with no login required, that shows Iran's internet quality and an operator ranking based on real visit data, and works as a user acquisition channel.
* **Kiosk Mode:** a dedicated display mode for public screens (TV/monitor) that shows the realtime dashboard rotating across several projects, using a separate token.

## **Performance Service**

1\. Service overview

* **Purpose and use:** Shahin's Core Web Vitals monitoring service is designed to continuously track and assess the performance of key web pages against user-experience metrics (as defined by Google). It helps site owners and managers proactively keep their site performing well, without relying on third-party tools or manual checks.  
* **Value proposition:**

Continuous monitoring of user experience (UX) quality on critical pages.

Early detection of performance degradation.

Real-time alerts for critical issues.

Full integration with the Shahin Telegram bot for notifications.

Ideal for landing pages, high-traffic pages, and SEO-sensitive URLs.

Reduced reliance on Google Search Console or PageSpeed Insights.

2\. Functional requirements (core capabilities)

* Add URLs for continuous monitoring.  
* Periodic reporting.  
* Integration with the Telegram bot.  
* A dedicated Performance Dashboard.
* **Real User Experience:** measures Core Web Vitals from real users' browsers (Field/RUM) per page — complementing Lighthouse lab tests; with a Google-style pass/fail verdict and breakdowns by mobile/desktop and Iranian operators. It is offered in two places: a summary section in the Pages dashboard's Side Panel and the full report in the Performance service. (Document: `Performance-Service/PRD-Real-User-Experience.md`)

3\. User Stories

* **As a site manager,** I want to add the URLs I care about to continuous monitoring so I can track their performance over time without checking manually.  
* **As a site manager,** I want to view, edit or delete my list of monitored URLs so my list of important pages is always up to date.  
* **As a site manager,** I want to receive the status of each URL added to the dashboard so I always know how well they are performing.  
* **As a site manager,** I want to connect my account to the Shahin Telegram bot so we receive automatic performance notifications on Telegram.  
* **As a site manager,** I want to produce comprehensive performance reports so I can share the resulting insights with stakeholders and document improvements.  
* **As a site manager,** I want to receive actionable recommendations based on performance data so I know how to improve my Core Web Vitals score.

4\. Metrics Definitions (Core Web Vitals)

* **LCP (Largest Contentful Paint):** the time it takes for the largest visible content element in the viewport to render.  
* **FID (First Input Delay):** the time between the user's first interaction and the browser's response (being replaced by INP).  
* **INP (Interaction to Next Paint):** measures the page's overall responsiveness based on the latency of all interactions.  
* **CLS (Cumulative Layout Shift):** measures visual stability, i.e. how much the page layout shifts unexpectedly while loading.  
* **FCP (First Contentful Paint):** the time from when the page starts loading until the first piece of content is rendered on screen.

## **SEO Service**

Capability 1: Site Structure Analytics  
This capability is one of Shahin's key strengths in the SEO service. It lets users analyze the SEO performance and behavior of their pages hierarchically, as a tree (based on the URL path). Shahin collects and cleans Search Console data and intelligently groups it into content, language and logical paths, so the user can:

* Identify the sections, languages or pages with the largest/smallest share of Impressions, Clicks, CTR and average Position.  
* Track each section's performance changes against past time ranges.  
* Quickly spot performance drops or growth opportunities within the site's content structure.  
* Make better decisions on content production, SEO improvement and resource allocation.

User story and requirements:

**As an SEO specialist or site owner,** I want to view my site's structure as a path-based tree, analyze each section's performance by SEO metrics and compare it with previous periods, so I can identify the areas that need improvement or expansion without guesswork.

* **As a user,** I want to see the site's paths in a tree structure so I understand how each section and subsection is organized.  
* **As a user,** I want to see clicks, impressions, CTR and position for each path.  
* **As a user,** I want to see each KPI's change versus the previous period (as a +/- percentage) so I can identify upward or downward trends.  
* **As a user,** I want to see each KPI's Trend Chart next to it so I can understand the situation at a glance.

Acceptance criteria (Must Have):

* Show the structure as a tree (Folder → Subfolder → Page).  
* Show the 4 main KPIs for each path.  
* Show the percentage and amount of change versus the previous period.  
* A date range picker.  
* The ability to turn period comparison on and off.  
* The ability to expand and collapse paths (Expand/Collapse).  
* Show a trend chart for each KPI.

Capability 2: Content Stability States  
Content stability analysis is a capability that assesses each page's content performance over time and divides pages into three groups based on their SEO trend:

1. **Evergreen:** content that has maintained its performance without a noticeable drop.  
2. **Raised Evergreen:** content with a positive, growing performance trend.  
3. **Fallen Evergreen:** content that has declined and needs review or updating.

This feature helps users recognize the stability or volatility of content performance without tedious manual chart analysis, and make data-driven decisions to maintain, improve or redesign content.

User story:

**As an SEO specialist,** I want to see content performance trends at the page and query level so I understand which URLs and keywords are growing, declining or stable, and can decide on updates or a strategy review.

* **As a user,** I want to see a list of pages with their state (Evergreen / Raised / Fallen) and key metrics.  
* **As a user,** I want to see each page's and query's metric changes versus the previous period, so I can analyze the trend beyond point-in-time numbers.

Capability 3: AI Visibility  
This capability measures whether, when someone asks an AI assistant about the customer's line of business, the customer's brand is named in the answer or a competitor's is. For every project whose plan includes it, Shahin builds a prompt list automatically (with a language model, not from Search Console), asks it of the engines periodically and analyzes the answers. The data is a sample, not a census. It is not built yet; its reference document is [PRD-AI-Visibility.md](SEO-Service/AI-Visibility/PRD-AI-Visibility.md).

* Mention rate of the brand and its competitors, broken out by engine and by prompt, with no composite score.  
* The full text of every answer, so the tone and position in which the brand was introduced can be judged.  
* The sources the answers cite, in two views: all cited sources, and the customer's own site pages.  
* An explicit separation of "not mentioned" from "not measured", and of "mentioned" from "the site was cited".

User story:

**As a marketer,** I want to know whether, when someone asks ChatGPT about my line of business, our brand is named in the answer or our competitor's is, so I understand where the gap is.

* **As a marketer,** when my plan includes this capability, I want the topics, prompts and competitors prepared automatically, without entering anything.  
* **As the content team,** I want to know which sources, and which pages of my own site, the answers quote.

Acceptance criteria (Must Have):

* Automatic start for every project whose plan includes the capability, with no setup screen and no empty state.  
* An editable prompt list, with changes applied from the next run.  
* Results broken out by engine, not as a single average.  
* Branded prompts left out of every comparison with competitors.  
* The sampled nature of the data visible in the product itself.

## **Events Service**

Overview

* **Purpose and use:** the Event System is Shahin's core infrastructure for tracking user behavior beyond a simple pageview. Events are the rawest and most valuable unit of data, and they form the basis of all behavioral analysis, conversion funnels and engagement reports.
* **Value proposition:**

**Immediate value:** meaningful behavioral data available from the first day the script is installed.

**Shorter Time to Value:** no need to define events from scratch, thanks to predefined events.

**No manual-registration friction:** unlike tools such as GA4, the Schema defines everything in advance and solves the Cardinality problem from day one.

**Domain scalability:** the ability to design a dedicated event pack for each domain and expand Shahin into different markets.

**Foundation for advanced reporting:** standard events form the basis of funnels, reports and more advanced capabilities (Engagement, Session Replay and AI Insights).

Core capabilities

1. **Four-tier model (Tier Model):**

Tier 0 (Auto-collected): fully automatic events that need no action (`shahin_page_view`, `shahin_session_start`, `shahin_first_visit`, `shahin_return_visit`, `shahin_client_error`), along with a broad set of Auto-properties.

Tier 1 (Enhanced): events that can be enabled with a Toggle and no code (scroll depth, outbound click, form start/submit, video, file download, search).

Tier 2 (Recommended / Domain Packs): events with a predesigned Schema that the site's developer implements.

Tier 3 (Custom): fully custom user events (phase 2).

2. **Naming rules:** snake_case, the object_action pattern, the reserved `shahin_` prefix, and case normalization.
3. **Smart display of Properties:** each parameter is typed as a Dimension, Metric or Identifier through the Schema, with no manual registration.
4. **Conversion Events:** any event can be flagged as a Conversion with a Toggle (a limit of 30 events per project, not retroactive).
5. **No-Backfill rule:** each event's statistics start from the moment it is enabled or implemented.
6. **Schema validation and Debug/Live Events:** shows Schema errors and a Real-time view to verify the implementation.
7. **Domain Packs:** a news and media pack covering content, multimedia, engagement, content discovery, user account and business groups; and an on-demand video (VOD) pack being defined (planned), focused on playback quality of experience (QoE) and covering the SVOD and TVOD models.

User Stories

* **As a site manager:** I want to see which events are recorded automatically so I know what data is collected from day one.
* **As a site manager:** I want to enable or disable Enhanced events with a Toggle so I get more behavioral data without writing code.
* **As a site manager:** I want to choose my site type during Onboarding and see the recommended events so I know which events should be implemented.
* **As a site developer:** I want a Real-time view of incoming events so I can verify the implementation without waiting for reports.

## **Identity Service**

Overview

* **Purpose and use:** the Identity and Access service manages user authentication and access control in Shahin; from easy sign-in and sign-up (including Sign in with Google) to granting and revoking role-based access to projects, plus a centralized dashboard for monitoring and managing account security.
* **Value proposition:**

**Low-friction sign-in:** flexible sign-up with just one verified method (email or mobile) and the option to Skip the second method, plus sign-in and sign-up with Google with no separate password and a faster Onboarding. Verification of the second method happens gradually (Nudging Banner) and before any sensitive operation.

**Account linking:** the ability to link a Google account to an existing account, without creating a duplicate account.

**Fine-grained access control:** role-based access (Owner / Admin / Viewer) with SudoGuard protection on sensitive operations.

**Proactive access granting:** access can be granted even to users who have not signed up yet (automatic linking after sign-up).

**Unified security:** a centralized security dashboard for identity status, two-factor authentication, active sessions and access review.

Core capabilities

1. **Access Management / RBAC:**

Grant project access by choosing a role (Admin / Viewer) via email or mobile, even for users who have not signed up yet (Pending), with automatic linking after sign-up.

Project roles: Owner, Admin and Viewer, each with defined access levels; every project must always have one Owner. The Viewer role is read-only and has no actions that export data or make changes — including in Session Replay, where creating a share link and highlighting a session are blocked for this role.

Access revocation is a soft-delete; granting and revoking require SudoGuard (OTP) confirmation and apply only to Verified projects.

2. **Google SSO:**

Passwordless sign-in and sign-up with a Google account, based on OAuth 2.0 with PKCE.

The Google account is linked to an existing account when the email matches; the received email is recorded as Verified.

3. **Security Tab:**

Identity Verification: manage the verification status of email and mobile.

Two-factor authentication (TOTP): enabled with an Authenticator App; disabling it requires OTP re-confirmation.

Active Sessions: shows logged-in devices and lets the user sign out of one or all devices.

Project Access Review: review the access granted, broken down by project.

User Stories

* **As a project owner:** I want to give my team members access so they can view or manage the analytics data.
* **As a new user:** I want to sign up with my Google account so I can enter Shahin without creating a separate password.
* **As an existing user:** I want to connect my Google account to my Shahin account so I can also sign in with Google in the future.
* **As a Shahin user:** I want a dedicated "Security" tab so I can manage my identity status, two-factor authentication, active sessions and my projects' access.

## **Integrations Service**

Overview

* **Purpose and use:** the Integrations service makes it simple to connect Shahin to external platforms. The first integration is the WordPress plugin, which places a compact version of the analytics dashboard directly in the WordPress admin panel (`/wp-admin`) and connects the site to Shahin without touching code.
* **Value proposition:**

**Fast installation:** connect without needing technical access.

**Automatic Tracker activation:** no code changes.

**Easy domain verification:** verification happens in the project creation flow through the plugin, instead of downloading and uploading a file.

**Integrated experience:** access to the analytics dashboard from inside `/wp-admin`.

Core capabilities

1. **Get Started:** two parallel paths — connecting with an API Key for users who already have an active project, and a step-by-step guide for new users.
2. **Overview page:** Acquisition metrics (Pageviews, Users, Sessions), Engagement, Retention, Top Pages and Referrer, with a date range filter.
3. **Realtime page:** realtime cards, a chart of the last 10 minutes, and realtime pages and traffic sources.
4. **Subscription page:** shows the active plan and the option to upgrade.
5. **Service Status page:** shows the status of Shahin's services (Analytics, Performance, SEO, Kiosk Mode).
6. **Automatic connection:** after a successful connection, the Verify Domain step automatically turns green and the Tracker script is automatically injected into every page.

User Stories

* **As a non-technical WordPress site owner:** I want to connect my site to Shahin by installing a plugin so I can see my site's stats without touching code.
* **As a user with an active project:** I want to enter just the API Key in the plugin so realtime monitoring of my site is enabled immediately.
* **As a site manager:** I want to see Realtime and Overview stats inside `/wp-admin` itself so I don't have to leave WordPress to view the data.

## **Plan & Billing Service**

Overview

* **Purpose and use:** the Plan & Billing service provides full management of plans, subscriptions, payments and usage control, built on the principle of "one subscription per project". Its Service Status section also lets the user see at a glance whether each Shahin service is active, limited or inactive, and how much of its Quota has been used.
* **Value proposition:**

**Status transparency:** at a glance, the user knows which service is active, limited or inactive and how much of each service's Quota has been used.

**Lower support load:** fewer support questions along the lines of "why isn't service X working?".

**Upsell opportunity:** the user sees directly where an Upgrade is needed.

**Service continuity:** an automatic return to the Free plan immediately after expiry, with no data deletion (Fallback Mode); there is no Grace Period — excess resources are deactivated starting from the newest, and data is preserved.

**Payment variety:** support for a range of payment methods (online, card-to-card transfer, cryptocurrency, international) and automatic Direct Debit.

Core capabilities

1. **Plan and project type management:** the super admin creates, edits, deletes and previews plans and defines features, limits and pricing per project type (CMS, E-commerce, General).
2. **Subscription management:** create, upgrade, renew and cancel subscriptions; each project has only one active subscription, and the subscription is tied to the project, not to the user account.
3. **Payment and invoicing:** start, process and confirm payments, apply discount codes, calculate the final price and generate invoices; supports monthly/annual payment and domestic and international gateways.
4. **Direct Debit:** enables recurring automatic payment with the user's authorization; only users with Owner access may enable it.
5. **Usage control and limits:** tracks usage, enforces caps (Page Views, number of users, Web Vitals URLs), calculates overage and, on expiry, returns the project to the Free plan immediately (no grace period).
6. **Trial period and notifications:** activates a free trial period (once per user) and sends renewal reminders and end-of-period notifications.
7. **Service Status:** shows the status of four services (Analytics, Performance, SEO, Kiosk Mode) with four states — `ACTIVE`, `LIMIT_REACHED`, `ACTIVATION_REQUIRED` and `UPGRADE_REQUIRED` — based on the active plan's Quota.
8. **Enterprise / Private Plan:** for projects beyond the public catalog's caps, an in-product request → review → offer → acceptance cycle; the super admin offers a dedicated plan with negotiated caps and price and a validity period (10 days by default), and the buyer accepts it in the product. (Full definition in `Plan-&-Billing/PRD-Enterprise-Private-Plan.md`)

User Stories

* **As a site manager:** I want to see the status of each Shahin service in the project settings so I can understand each service's state without contacting support, and whether I need to Upgrade.
* **As a website manager:** I want to compare Shahin's plans so I can choose the best option and start the purchase process.
* **As a website manager with an active subscription:** I want to manage my subscription (payment history, plan upgrade, auto-renewal and invoice download) so I can make the changes I need.
* **As a website manager:** I want to receive a reminder before my subscription ends so my services are not interrupted.
* **As a website manager who has exceeded the limits:** I want my data to be preserved and to return to the Free plan immediately after expiry (without a complete service cutoff), so I have time to decide about upgrading.


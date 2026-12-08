# Onboarding

Use this for the “how it works” beat in the video.

## Web / dashboard

1. **Register** — verify an email or mobile number (one verified method is enough to enter).
2. **Create a project** — enter the primary domain.
3. **Verify ownership** — upload the verification file to the host's root folder and click
   “Check code”.
4. **Choose a plan** — Free, Plus or Pro; CMS plans for Asam ecosystem users.
5. **Activate services** — Analytics, Performance and/or SEO.
6. Optionally complete a second verification method and enable TOTP.

## Android app

1. Install **SHAHIN** from your store.
2. Three intro slides: “Reliable infrastructure, always-on access” → “Sustainable analytics for your
   business future” → “Precise insights, in the blink of an eye”.
3. Sign in with the web login (email or mobile OTP) inside the app.
4. The dashboard opens; add the home-screen widget from the widget setting screen.
5. Configure each widget: website, theme (system/light/dark), language (system/fa/en), background
   opacity.

## Widget

- Shows the project title, real-time / today / yesterday page views, growth and a 7-day histogram.
- Refreshes automatically while the app has a session.
- If the session expires, the widget shows “Open the app to sign in”; it never renders a blank
  configured widget.

## Source

- `product/product-document/Help-Center/Getting-Started.md`
- `client-apps/android/app/src/main/res/values/strings.xml` (`intro_*`, `widget_*`)
- `03-app/ui-copy/onboarding-and-widget-copy.md`

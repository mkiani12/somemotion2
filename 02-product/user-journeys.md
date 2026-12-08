# User Journey & Workflows {#user-journey-&-workflows}

1)  User Registration Flow  
2)  Login Flow  
3) Forgot Password Flow  
4) Add Project Flow  
5) Activate services  
6) Buy a subscription


## User Registration Flow  


**New logic: flexible (single-method) sign-up.** To reach the dashboard, the user only needs to verify one method (email or mobile). The entry point determines the next steps:

**Flow A: first sign-in with email**
1. The user enters an email → verifies the email OTP code.
2. Collect "First and last name" (required).
3. Collect a mobile number + a "Skip for Now" button.
   - If entered: mobile OTP → enter the dashboard.
   - If skipped: go straight to the dashboard.

**Flow B: first sign-in with mobile**
1. The user enters a mobile number → verifies the mobile OTP code.
2. Collect "First and last name" (required).
3. Collect an email + a "Skip for Now" button.
   - If entered: email OTP → enter the dashboard.
   - If skipped: go straight to the dashboard.

After verification, the user is offered TOTP activation (skippable). A user with fewer than 2 verified methods sees a Nudging Banner after sign-in prompting them to verify the second method, and until they are Fully Verified, three sensitive operations (deleting a project, buying a subscription, granting access) stay blocked. The canonical definition of this logic is in `User-Behavior-Access-Structure.md`.


## Login Flow  


**New logic:** after login, the system checks whether TOTP is enabled for this account:
- If **yes**: the user is sent to a simple page to enter the 6-digit code from their authenticator app, then to the dashboard.
- If **no**: straight to the dashboard.


## Forgot Password Flow

## Add Project Flow

## Activate services

## Buy a subscription  

# App Rebranding Checklist
*Use this checklist every time you copy this project to create a new wallpaper app.*

---

## 1. App Identity

| # | File | What to Change | Current Value |
|---|------|---------------|---------------|
| 1 | `app/build.gradle.kts` | `applicationId` | `com.droidates.s26ultrawallpapers` |
| 2 | `app/build.gradle.kts` | `versionCode` | `3` → reset to `1` |
| 3 | `app/build.gradle.kts` | `versionName` | `"1.3"` → reset to `"1.0"` |
| 4 | `app/src/main/res/values/strings.xml` | `app_name` string | `S26 Ultra Wallpapers` |
| 5 | `config/AppConfig.kt` | `APP_NAME` | `"S26 Ultra Wallpapers"` |
| 6 | `config/AppConfig.kt` | `DEVELOPER_NAME` | `"Droidates"` |
| 7 | `config/AppConfig.kt` | `SUPPORT_EMAIL` | `"droidates@gmail.com"` |

---

## 2. Firebase

> **Easiest approach:** Delete `google-services.json` and replace it with the one downloaded
> from your new Firebase project. Then update the constants below.

| # | File | What to Change | Notes |
|---|------|---------------|-------|
| 8 | `app/google-services.json` | **Replace entire file** | Download from new Firebase project console |
| 9 | `config/AppConfig.kt` | `GOOGLE_WEB_CLIENT_ID` | Copy Web Client ID from Firebase Auth → Google Sign-In settings |

---

## 3. Firestore Collection Paths

> All paths are centralised in `AppConfig.kt`. Changing them here updates the whole app.
> Match these **exactly** to your new Firebase database structure.

| # | Constant | Current Value | What it controls |
|---|----------|--------------|-----------------|
| 10 | `COLLECTION_HOME` | `"Samsung"` | Main wallpaper tab collection |
| 11 | `COLLECTION_TRENDING` | `"TrendingWallpapers"` | Trending tab collection |
| 12 | `COLLECTION_CATEGORIES` | `"Categories"` | Categories tab collection |
| 13 | `COLLECTION_BANNERS` | `"Banners"` | Top-level banners collection |
| 14 | `DOCUMENT_BANNERS_APP` | `"SamsungWallpapers"` | App namespace inside Banners |
| 15 | `COLLECTION_BANNERS_SUB` | `"S26UltraWallpapersBanners"` | Sub-collection inside banner namespace |
| 16 | `COLLECTION_USERS` | `"Users"` | Top-level users collection |
| 17 | `DOCUMENT_USERS_APP` | `"SamsungWallpapers"` | App namespace inside Users |
| 18 | `COLLECTION_USERS_SUB` | `"S26UltraAndroidUsers"` | Sub-collection where user docs are stored |
| 19 | `DOCUMENT_APP_UPDATE` | `"S26UltraWallpapers"` | Document path used for force-update checks |
| 20 | `COLLECTION_FEATURE_REQUESTS` | `"RequestedUpdates"` | Feature request collection |

---

## 4. Google Play Billing

> Create these products in **Google Play Console → Monetise → Products** first,
> then update the IDs here.

| # | File | Constant | Current Value |
|---|------|----------|--------------|
| 21 | `config/AppConfig.kt` | `BILLING_LIFETIME_ID` | `"s26ultralifetime"` |
| 22 | `config/AppConfig.kt` | `BILLING_LIFETIME_FALLBACK_PRICE` | `"₹199"` — match Play Console price |
| 23 | `data/repository/BillingRepository.kt` | `PREMIUM_MONTHLY_SUBSCRIPTION_ID` | `"s26ultra_monthly"` — legacy subscribers only |
| 24 | `data/repository/BillingRepository.kt` | `PREMIUM_YEARLY_SUBSCRIPTION_ID` | `"s26ultrayearly"` — legacy subscribers only |

> Items 23–24 are kept for acknowledging existing subscribers' purchases. Update them if your new app will also have monthly/yearly plans.

---

## 5. AdMob

> Get all IDs from **AdMob Console → Apps → your new app**.

| # | File | What to Change | Current Value |
|---|------|---------------|--------------|
| 25 | `AndroidManifest.xml` | `com.google.android.gms.ads.APPLICATION_ID` meta-data | `ca-app-pub-6427410984085546~3321902833` |
| 26 | `config/AppConfig.kt` | `AD_INTERSTITIAL_ID` | `ca-app-pub-6427410984085546/3948588790` |
| 27 | `config/AppConfig.kt` | `AD_REWARDED_ID` | `ca-app-pub-6427410984085546/7907180954` |
| 28 | `config/AppConfig.kt` | `AD_NATIVE_ID` | `ca-app-pub-6427410984085546/5864740469` |

> **Important:** Use test IDs during development. Replace with real IDs only before release.
> Test Interstitial: `ca-app-pub-3940256099942544/1033173712`
> Test Native: `ca-app-pub-3940256099942544/2247696110`

---

## 6. Room Database

| # | File | Constant | Current Value |
|---|------|----------|--------------|
| 29 | `config/AppConfig.kt` | `DATABASE_NAME` | `"wallpaper_database"` |
| 30 | `config/AppConfig.kt` | `TABLE_FAVORITES` | `"s26ultrafavorites"` |
| 31 | `data/local/entity/FavoriteEntity.kt` | `@Entity(tableName = ...)` | Must match `TABLE_FAVORITES` above |

> After changing the table name, **increment the Room database version** in the `@Database` annotation and add a migration.

---

## 7. SharedPreferences

| # | File | Constant | Current Value |
|---|------|----------|--------------|
| 32 | `config/AppConfig.kt` | `PREFS_NAME` | `"s26ultra_wallpapers_prefs"` |

---

## 8. Notification Channels

| # | File | String Key | Current Value |
|---|------|-----------|--------------|
| 33 | `res/values/strings.xml` | `default_notification_channel_id` | `"wallpaper_notifications"` |
| 34 | `res/values/strings.xml` | `default_notification_channel_name` | `"Wallpaper Updates"` |
| 35 | `res/values/strings.xml` | `promo_notification_channel_id` | `"promo_notifications"` |
| 36 | `res/values/strings.xml` | `promo_notification_channel_name` | `"Promotions"` |

---

## 9. Download Folder Name

| # | File | Constant | Current Value |
|---|------|----------|--------------|
| 37 | `config/AppConfig.kt` | `DOWNLOAD_FOLDER_NAME` | `"S26UltraWallpapers"` |

> This is the folder name that appears in the user's Downloads / Pictures gallery.

---

## 10. Privacy Policy, Terms of Use & Licenses

| # | File | What to Change |
|---|------|---------------|
| 38 | `config/AppConfig.kt` | `URL_PRIVACY_POLICY` — host on your own site |
| 39 | `config/AppConfig.kt` | `URL_TERMS_OF_USE` — host on your own site |
| 40 | `config/AppConfig.kt` | `URL_LICENSES` — host on your own site |
| 41 | `utils/PolicyContent.kt` | Full privacy policy text — replace all occurrences of `S26 Ultra Wallpapers`, `Droidates`, `droidates@gmail.com` |
| 42 | `utils/PolicyContent.kt` | Full terms of use text — same replacements |
| 43 | `res/values/strings.xml` | Any strings referencing Samsung, S26, or Droidates |

---

## 11. Theme & Style Names

> These are cosmetic / code hygiene but avoid confusion in future.

| # | File | Current Name | Change To |
|---|------|-------------|-----------|
| 44 | `AndroidManifest.xml` | `Theme.IPhone17Wallpapers` | `Theme.YourNewAppName` |
| 45 | `res/values/themes.xml` | `Theme.IPhone17Wallpapers` | Match above |
| 46 | `res/values/splash_themes.xml` | `Theme.IPhone17Wallpapers.Splash` | Match above |
| 47 | `res/values-night/splash_themes.xml` | `Theme.IPhone17Wallpapers.Splash` | Match above |

---

## 12. App Icons & Onboarding Images

| # | What | Location | Notes |
|---|------|----------|-------|
| 48 | Launcher icon | `res/mipmap-*/ic_launcher*` | Replace all densities (mdpi, hdpi, xhdpi, xxhdpi, xxxhdpi) + adaptive icon |
| 49 | Notification icon | `res/drawable/ic_notification*` | Must be white/transparent, no colour |
| 50 | Onboarding screen 1 | `res/drawable/onboarding_screen1` | Replace with new app artwork |
| 51 | Onboarding screen 2 | `res/drawable/onboarding_screen2` | Replace with new app artwork |
| 52 | Onboarding screen 3 | `res/drawable/onboarding_screen3` | Replace with new app artwork |
| 53 | Paywall carousel images | Loaded from Firestore URLs | Ensure new Firestore collection has wallpaper images |

---

## 13. Onboarding & Paywall Copy

| # | File | What to Change |
|---|------|---------------|
| 54 | `ui/screens/OnboardingScreen.kt` | Title: `"Welcome to S26 Ultra Wallpapers"` → new app name |
| 55 | `ui/screens/OnboardingScreen.kt` | Description text referencing Samsung/S26 |
| 56 | `ui/screens/OnboardingPaywallScreen.kt` | Feature checklist items if device-specific |
| 57 | `ui/screens/PremiumScreen.kt` | Feature checklist items if device-specific |

---

## 14. Play Store Listing (Outside Code)

| # | What | Notes |
|---|------|-------|
| 58 | App title | New app name |
| 59 | Short description | Update for new device/brand |
| 60 | Full description | Update for new device/brand |
| 61 | Screenshots | Capture from new app |
| 62 | Feature graphic | New brand artwork |
| 63 | Content rating | Re-complete questionnaire |
| 64 | Lifetime product | Create in Monetise → Products with new product ID |
| 65 | SHA-1 fingerprint | Add new keystore SHA-1 in Firebase project settings |

---

## Quick-Start Order

Follow this sequence to avoid build errors:

```
Step 1  → Create new Firebase project → download google-services.json
Step 2  → Create new AdMob app → note all ad unit IDs
Step 3  → Create Play Console app → create billing product
Step 4  → Update config/AppConfig.kt  (items 5–7, 10–20, 21–22, 26–28, 29–30, 32, 37–40)
Step 5  → Update app/build.gradle.kts  (items 1–3)
Step 6  → Replace google-services.json  (item 8)
Step 7  → Update AndroidManifest.xml  (item 25, item 44)
Step 8  → Update res/values/strings.xml  (items 4, 33–36)
Step 9  → Update themes.xml + splash_themes.xml  (items 45–47)
Step 10 → Replace app icons & onboarding images  (items 48–52)
Step 11 → Update PolicyContent.kt  (items 41–42)
Step 12 → Update Room @Entity tableName  (item 31)
Step 13 → Build debug APK → smoke test all screens
Step 14 → Replace test AdMob IDs with real IDs
Step 15 → Build release AAB → upload to Play Console
```

---

## Common Mistakes

- **Forgetting AdMob App ID in Manifest** → app crashes on launch with `Missing application ID` error
- **Mismatching Room table name** between `AppConfig.TABLE_FAVORITES` and `@Entity(tableName)` → `SQLiteException` at runtime
- **Wrong Firestore paths** → blank home/trending screens with no error (silent empty state)
- **Old SHA-1 in Firebase** → Google Sign-In silently fails
- **Billing product ID mismatch** → purchase flow opens but returns `ITEM_UNAVAILABLE`
- **Not updating fallback price** → paywall shows old price when Play Billing is slow to load
- **Using production AdMob IDs during testing** → AdMob account flagged for invalid traffic

---

## Claude Code Kickoff Prompt

*Copy this entire prompt and paste it into Claude Code at the start of a new rebranded project session. Fill in the bracketed values before sending.*

```
I have copied the S26 Ultra Wallpapers Android project and I am rebranding it as a new
wallpaper app. The project is already open in this directory. Here are the new values
for this app:

NEW APP DETAILS
--------------
App Name:              [e.g. Pixel 10 Wallpapers]
Package Name:          [e.g. com.droidates.pixel10wallpapers]
Developer Name:        [e.g. Droidates]
Support Email:         [e.g. droidates@gmail.com]
Download Folder Name:  [e.g. Pixel10Wallpapers]
Version Code:          1
Version Name:          1.0

FIREBASE
--------
google-services.json:  Already replaced in app/ directory
Google Web Client ID:  [paste from Firebase Auth → Google Sign-In settings]

FIRESTORE COLLECTION PATHS
--------------------------
Home wallpapers collection:      [e.g. Google]
Trending collection:             [e.g. TrendingWallpapers]
Categories collection:           [e.g. Categories]
Banners top-level collection:    [e.g. Banners]
Banners app namespace document:  [e.g. GoogleWallpapers]
Banners sub-collection:          [e.g. Pixel10Banners]
Users top-level collection:      [e.g. Users]
Users app namespace document:    [e.g. GoogleWallpapers]
Users sub-collection:            [e.g. Pixel10AndroidUsers]
AppUpdate document name:         [e.g. Pixel10Wallpapers]
Feature requests collection:     [e.g. RequestedUpdates]

GOOGLE PLAY BILLING
-------------------
Lifetime product ID:   [e.g. pixel10lifetime]
Fallback price:        [e.g. ₹199]
(No monthly/yearly plans for new app — lifetime only)

ADMOB
-----
AdMob App ID:          [e.g. ca-app-pub-XXXXXXXXXXXXXXXX~XXXXXXXXXX]
Interstitial Ad ID:    [e.g. ca-app-pub-XXXXXXXXXXXXXXXX/XXXXXXXXXX]
Rewarded Ad ID:        [e.g. ca-app-pub-XXXXXXXXXXXXXXXX/XXXXXXXXXX]
Native Ad ID:          [e.g. ca-app-pub-XXXXXXXXXXXXXXXX/XXXXXXXXXX]
(Use test IDs for now — I will tell you when to switch to real IDs)

ROOM DATABASE
-------------
Database name:   [e.g. pixel10_wallpaper_db]
Table name:      [e.g. pixel10favorites]

SHARED PREFERENCES
------------------
Prefs file name: [e.g. pixel10_wallpapers_prefs]

NOTIFICATION CHANNELS
---------------------
Default channel ID:   [e.g. pixel10_notifications]
Default channel name: [e.g. Wallpaper Updates]
Promo channel ID:     [e.g. pixel10_promo_notifications]
Promo channel name:   [e.g. Promotions]

URLS (host these pages yourself before release)
-----------------------------------------------
Privacy Policy URL:  [e.g. https://www.droidates.com/p/privacy-policy-pixel10.html]
Terms of Use URL:    [e.g. https://www.droidates.com/p/terms-pixel10.html]
Licenses URL:        [e.g. https://www.droidates.com/p/licenses-pixel10.html]

ONBOARDING
----------
Welcome title:       [e.g. Welcome to Pixel 10 Wallpapers]
Welcome description: [e.g. Explore a handpicked collection of stunning wallpapers
                      designed for Pixel 10.]

THEME NAME
----------
New theme name: [e.g. Pixel10Wallpapers]
(replaces Theme.IPhone17Wallpapers everywhere)

---

TASK: Apply all of the above rebranding changes to this project now, one section at a time,
in the following order:

1. config/AppConfig.kt — update all constants
2. app/build.gradle.kts — applicationId, versionCode, versionName
3. AndroidManifest.xml — AdMob App ID meta-data, theme name
4. res/values/strings.xml — app_name, notification channel strings
5. res/values/themes.xml + res/values/splash_themes.xml + res/values-night/splash_themes.xml — rename theme
6. utils/PolicyContent.kt — replace all occurrences of the old app name, developer name,
   and email with the new values throughout the privacy policy and terms of use text
7. data/local/entity/FavoriteEntity.kt — update @Entity(tableName) to match new TABLE_FAVORITES
8. data/repository/BillingRepository.kt — update PREMIUM_MONTHLY_SUBSCRIPTION_ID and
   PREMIUM_YEARLY_SUBSCRIPTION_ID to new product IDs (even if unused, keep for legacy)
9. ui/screens/OnboardingScreen.kt — update welcome title and description text
10. ui/screens/OnboardingPaywallScreen.kt — update any device-specific feature checklist text
11. ui/screens/PremiumScreen.kt — update any device-specific feature checklist text

After all changes are made:
- Do a grep search for the old app name "S26 Ultra", "s26ultra", "IPhone17", "iphone17",
  "Samsung" across all .kt and .xml files and report any remaining occurrences I need to
  handle manually (like image assets or Play Console listing)
- Build the debug APK to confirm there are no compile errors
- Commit all changes with message "Rebrand to [New App Name]"

Do not touch google-services.json (already replaced), app icons, or onboarding image
drawables — I will replace those manually.
```

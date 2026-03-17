# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Android wallpaper application for Samsung Galaxy S26 Ultra, built with Jetpack Compose, Hilt DI, Firebase (Firestore + Auth + FCM), Room, AdMob, and Google Play Billing. Rebranded from iPhone17Wallpapers.

- **Package:** `com.droidates.s26ultrawallpapers`
- **Min SDK:** 28 (Android 9) | **Target SDK:** 36 (Android 15)
- **Language:** Kotlin only

## Build Commands

```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Build release AAB (for Play Store)
./gradlew bundleRelease

# Run unit tests
./gradlew test

# Run a single unit test class
./gradlew test --tests "com.droidates.s26ultrawallpapers.ExampleUnitTest"

# Lint check
./gradlew lint

# Clean build
./gradlew clean assembleDebug
```

## Architecture

**Pattern:** MVVM with Hilt dependency injection, Jetpack Compose UI, single-Activity.

### Layer structure
- **`model/`** — Plain data classes (`Wallpaper`, `Category`, `Banner`, `User`, `PremiumPlan`)
- **`data/`** — Data sources: `repository/` (Firebase + Billing), `local/` (Room DB for favorites), `preferences/` (DataStore)
- **`di/`** — Hilt modules wiring repositories, Firebase, AdMob, Room, image loading (Coil)
- **`viewmodel/`** — One ViewModel per screen; key ones: `HomeViewModel`, `DetailViewModel`, `CategoryViewModel`, `TrendingViewModel`, `AuthViewModel`, `PremiumViewModel`, `AdViewModel`
- **`ui/screens/`** — Full screens (`MainScreen`, `DetailScreen`, `CategoryScreen`, `FavoritesScreen`, `OnboardingScreen`, `PremiumScreen`, `SettingsScreen`, `EditWallpaperScreen`, `HelpScreen`)
- **`ui/screens/tabs/`** — Tab content composables (`HomeTabScreen`, `TrendingTabScreen`, `CategoriesTabScreen`, `FavoritesTabScreen`)
- **`ui/components/`** — Reusable composables; notable: `FastWallpaperCard`, `WallpaperGrid`, `NativeAdCard`, `SetWallpaperBottomSheet`, `WallpaperCarousel`
- **`navigation/`** — `NavGraph`, `Screen` sealed class, `NavigationItem`
- **`notifications/`** — FCM service + notification permission handling
- **`workers/`** — WorkManager tasks for background initialization
- **`utils/`** — `AdManager`, `ImageUtils`, `FirestorePaginator`, `DownloadManager`, `PreferencesManager`, `WallpaperDiskCache`, `ScrollOptimizer`, `RefreshRateManager`, and more

### Firestore collection structure
The app reads from these Firestore paths (do NOT rename these — they are live database keys):
- `Apple/` — Main wallpaper collection (home tab)
- `TrendingWallpapers/` — Trending tab wallpapers
- `Banners/iPhoneWallpapers/iPhone17Banners/` — Banner carousel
- `iPhoneWallpapers/iPhone17AndroidUsers/` — User records (AuthViewModel)

### Key internal identifiers (must match Play Console / local DB)
- Room table: `s26ultrafavorites`
- SharedPrefs key: `s26ultra_wallpapers_prefs`
- Play Billing product IDs: `s26ultra_monthly`, `s26ultrayearly`, `s26ultralifetime`

## Key Dependencies

Managed via `gradle/libs.versions.toml`:
- Compose BOM: `2024.09.00`, Kotlin: `2.0.21`, AGP: `9.0.1`
- Hilt for DI, Coil for image loading, Room for local DB, DataStore for preferences
- Firebase (Analytics, Firestore, Storage, Auth, Messaging)
- Google Play Billing (`billing-ktx`), AdMob (`play-services-ads`)
- WorkManager + Hilt-Work for background tasks
- Compose Navigation, Material3, Material Icons Extended

## AdMob Configuration

Ad IDs are managed in `di/AdModule.kt`. Update them there and in `AndroidManifest.xml` (`com.google.android.gms.ads.APPLICATION_ID` meta-data) before release.

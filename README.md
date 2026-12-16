# Driver

Android navigation application prototype by Magickamy.

## Current stage

**Stage 1 — Navigation UI foundation**

The first APK is a visual prototype only. It demonstrates the matte-black layout, dimmed map treatment, radial edge vignette, glowing sample route, right-offset vehicle pointer, left-side route information and bottom-right speedometer.

The route and speed values are illustrative. Google Maps and live navigation are not connected yet.

## Build a test APK

Every push to `main` or `feature/**` triggers the Android Test APK workflow.

1. Open the repository's **Actions** tab.
2. Select **Android test APK**.
3. Open the latest successful run.
4. Download the `driver-debug-<run number>` artifact.
5. Extract the ZIP and install `app-debug.apk` on an Android device.

For local builds, use JDK 17 and Gradle 8.13:

```bash
gradle --no-daemon :app:assembleDebug
```

## Planned stages

1. UI foundation and repeatable APK delivery.
2. Google Navigation SDK integration and real map rendering.
3. Live navigation lifecycle, routes and maneuver feed.
4. Places search, favorites and recent destinations.
5. Background navigation, automotive layouts and hardening.

## Google Cloud setup

Google Navigation SDK integration will require a Google Cloud project with billing enabled, Navigation SDK for Android enabled, and an Android-restricted API key. Do not commit credentials to this repository.

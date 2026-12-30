# iOSLauncher

A minimal, clean Android launcher with an iOS-like look (rounded icons grid + search bar), built with Kotlin + Jetpack Compose.

## Features
- Lists all installed apps (via PackageManager)
- Rounded iOS-style icon grid (4 columns)
- Search bar
- Launch apps on tap
- Minimal permissions (no ads, no tracking, no billing)

## Build
Open this project in Android Studio (or another IDE with Android Gradle Plugin) and run `./gradlew assembleDebug`.

## Notes
- The project targets Android API 26+ (Android 8.0) and uses Jetpack Compose.
- The app declares itself as a HOME launcher via the `MAIN/HOME/DEFAULT` intent filter.
- No third-party ad/tracking/billing SDKs are included.

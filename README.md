# SANDEVISTAN

Native Android (Kotlin + Jetpack Compose) cybersecurity operations console. Milestone 1: installable APK with dashboard and navigation.

## Project Description

SANDEVISTAN is a native Android application built with Kotlin and Jetpack Compose, following a refined monochrome design system. It provides a cybersecurity operations console UI with dashboard navigation, module discovery, and device information panels. The application is designed to be modular, maintainable, and root-optional, with NON-ROOT as the default mode.

**Package ID:** `com.sandevistan.ready`
**Version:** 1.0.1 (versionCode 2) — visual redesign release

## Technology Stack

- **Language:** Kotlin
- **UI Toolkit:** Jetpack Compose with Material 3
- **Build System:** Gradle (AGP 9.0.0)
- **Architecture:** Modular, maintainable Android architecture with clean UI/logic separation
- **ViewModel:** lifecycle-aware components via `androidx.lifecycle:lifecycle-viewmodel-compose` and `lifecycle-runtime-compose`
- **Navigation:** `androidx.navigation:navigation-compose` with bottom navigation bar and sealed routes
- **Design Tokens:** `ui/theme/Color.kt`, `Type.kt`, `Shape.kt`, `Dimens.kt`
- **Minimum SDK:** Android 8.0 (API 26)
- **Target SDK:** 35 (Android 15)

## Build Instructions

```sh
# Local build (requires Android SDK on machine)
export ANDROID_HOME="$HOME/android-sdk"
printf 'sdk.dir=%s\n' "$ANDROID_HOME" > local.properties
./gradlew :app:assembleDebug
```

**Expected APK output:** `app/build/outputs/apk/debug/app-debug.apk`

**Verification:**
```sh
apksigner verify app/build/outputs/apk/debug/app-debug.apk
```

### GitHub Actions Build

The workflow (`.github/workflows/android-build.yml`) runs on pushes to `main`, pull requests and manual dispatch. It:

- Checks out the repository and sets up JDK 21
- Caches Gradle dependencies
- Removes the local aapt2 override from `gradle.properties`
- Runs unit tests (`:app:testDebugUnitTest`)
- Builds the debug APK (`:app:assembleDebug`)
- Uploads the `SANDEVISTAN-DEBUG-APK` artifact
- Publishes the APK to the `v1.0.1` GitHub Release

## Design System (v1.0.1)

- Background `#050505`, Surface `#0D0F11`, Elevated `#15181B`, Pressed `#1C2024`
- Borders `#262B30` and `#343B42`
- Text `#F2F4F5` primary, `#A5ADB4` secondary, `#7B858D` muted, `#4B535A` disabled
- Muted warning and danger tones for status badges — no neon
- Corner radii `10 / 14 / 20 / 28 dp`
- Spacing scale `4 / 8 / 12 / 16 / 24 / 32 dp`
- Sans-serif headings and body; monospace reserved for module codes, statuses and system values
- 1 dp borders, 48 dp minimum touch targets
- Edge-to-edge layout with Scaffold inset padding on every screen

## Root Architecture

- NON-ROOT is the default and only active mode
- Root status displayed as NOT ENABLED / NOT VERIFIED
- Capability registry declares root requirements for future optional ROOT mode
- Core application functionality never depends on root

## Screens

- **Dashboard** — System state, device status, root mode, module availability, recent activity, navigation
- **Modules** — 9 module entries (Network, Wireless, Website Security, Password Laboratory, Cryptography, Digital Forensics, CTF Toolkit, Hardware/IR, Reports), each displaying NOT IMPLEMENTED status
- **Module Detail** — Description, operating mode, capabilities, implementation status per module
- **Activity** — Local activity/history log with empty state
- **Settings** — Application info, device info, operating mode info, theme info, version info

## UI Architecture Notes

- Each screen lives in its own file under `ui/screens/`
- Shared components live in `ui/components/TerminalComponents.kt` (`ScreenHeader`, `KeyValueRow`, `TerminalSectionCard`, `ModuleCard`, `TerminalButton`, `StatusBadge`, etc.)
- Navigation routes are sealed in `ui/navigation/Routes.kt`
- Activity state is exposed via `StateFlow` and collected with lifecycle awareness
- Device telemetry is collected once through `DeviceTelemetryProvider` and cached in the ViewModel
- Release builds enable R8 minification and resource shrinking

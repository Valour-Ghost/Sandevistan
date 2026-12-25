# SANDEVISTAN

Native Android (Kotlin + Jetpack Compose) cybersecurity operations console. Milestone 1: installable APK with dashboard and navigation.

## Project Description

SANDEVISTAN is a native Android application built with Kotlin and Jetpack Compose, following a monochrome terminal design system. It provides a cybersecurity operations console UI with dashboard navigation, module discovery, and device information panels. The application is designed to be modular, maintainable, and root-optional, with NON-ROOT as the default mode.

**Package ID:** `com.sandevistan.ready`

## Technology Stack

- **Language:** Kotlin
- **UI Toolkit:** Jetpack Compose with Material 3
- **Build System:** Gradle (AGP 9.0.0)
- **Architecture:** Modular, maintainable Android architecture with clean UI/logic separation
- **ViewModel:** lifecycle-aware components via `androidx.lifecycle:lifecycle-viewmodel-compose` and `lifecycle-runtime-compose`
- **Navigation:** `androidx.navigation:navigation-compose` with bottom navigation bar and sealed routes
- **Design Tokens:** Monochrome terminal (`ui/theme/Color.kt`, `Type.kt`, `Shape.kt`, `Dimens.kt`)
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

This project includes a GitHub Actions workflow (`.github/workflows/android-build.yml`) that builds the app on every push to `main` and on pull requests targeting `main`. The workflow:

- Checks out the repository
- Sets up JDK 21 (Temurin distribution)
- Caches Gradle dependencies
- Makes the Gradle wrapper executable
- Runs unit tests (`:app:testDebugUnitTest`)
- Builds the debug APK (`:app:assembleDebug`)
- Uploads the APK as a named artifact (`SANDEVISTAN-DEBUG-APK`)

## APK Output Location

- **Path:** `app/build/outputs/apk/debug/app-debug.apk`
- **Size:** ~9.7 MB (Milestone 1)
- **Verification:** `apksigner verify app/build/outputs/apk/debug/app-debug.apk`

## GitHub Actions Instructions

The workflow is triggered on:
- Pushes to the `main` branch
- Pull requests targeting `main`
- Manual workflow dispatch (via the Actions UI)

To download the built APK:

1. Navigate to the **Actions** tab in the GitHub repository
2. Select the most recent "Sandevistan Android Build" workflow run
3. Click the **Artifacts** section on the right sidebar
4. Download the `SANDEVISTAN-DEBUG-APK` artifact
5. Verify with: `apksigner verify <downloaded-apk-path>`

## Milestone Status

**Milestone 1 — Complete**

All acceptance criteria verified:
- ✅ Native Android project exists
- ✅ Gradle configuration valid
- ✅ App compiles
- ✅ APK generated and signed
- ✅ Dashboard opens with functional navigation
- ✅ All bottom navigation destinations work
- ✅ All nine module screens open
- ✅ Monochrome terminal identity applied
- ✅ Package ID `com.sandevistan.ready` correct
- ✅ No fake security results displayed

## Design System

- Deep black background (#000000)
- Surface `#0A0A0A`, elevated `#121212`, pressed `#1A1A1A`
- White primary text (#FFFFFF)
- Secondary grey `#A8A8A8`, muted grey `#8A8A8A`, disabled `#5A5A5A`
- Monochrome borders `#2A2A2A` and `#333333`
- Sharp corners (0dp), 1dp borders, minimum 48dp touch targets
- Monospaced typography for terminal elements, minimum 11sp captions
- No green, blue, cyan or coloured glow
- Edge-to-edge layout with Scoped Scaffold inset padding on every screen

## Root Architecture

- NON-ROOT is the default and only active mode
- Root status displayed as NOT ENABLED / NOT VERIFIED
- Capability registry declares root requirements for future optional ROOT mode
- Core application functionality never depends on root

## Screens

- **Dashboard** — Device status, root mode, module availability, recent activity, quick navigation
- **Modules** — 9 module entries (Network, Wireless, Website Security, Password Laboratory, Cryptography, Digital Forensics, CTF Toolkit, Hardware/IR, Reports), each displaying NOT IMPLEMENTED status
- **Module Detail** — Description, operating mode, capabilities, implementation status per module
- **Activity** — Local activity/history log with empty state
- **Settings** — Application info, device info, operating mode info, theme info, version info

## UI Architecture Notes

- Each screen lives in its own file under `ui/screens/`
- Shared components are in `ui/components/TerminalComponents.kt`
- Navigation routes are sealed in `ui/navigation/Routes.kt`
- Activity state is exposed via `StateFlow` and collected with lifecycle awareness
- Device telemetry is collected once through `DeviceTelemetryProvider` and cached in the ViewModel
- Release builds enable R8 minification and resource shrinking

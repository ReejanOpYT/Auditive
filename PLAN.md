# Auditive from LastWave source

Base: LastWave-Native (open source, **GPL-3.0**), package `com.lastwave.app`, version 5.4.0 (code 41).
Working copy: this folder. Original zip untouched at /storage/emulated/0/Download/LastWave-Native-main.zip.

## What already exists in LastWave
- Login screen (`ui/auth/LoginScreen.kt`): YouTube Music web login + guest; Last.fm optional.
- Lyrics + artwork backgrounds: `FluidArtworkBackground.kt`, `LyricsAmbientBackdrop.kt`, `CanvasMotionBackdrop.kt`.
- Appearance settings: `ui/settings/SettingsAppearanceSection.kt`, theme in `ui/theme`.
- Dynamic launcher icon aliases (only one enabled), Android Auto, widgets, wear, C++ audio engine.

## Requested changes (from chat)
| # | Change | Status |
|---|--------|--------|
| 1 | One launcher icon; sub-apps inside app | exists as aliases; needs review |
| 2 | Login: Google + email/password, save songs/playlists | to add (needs OAuth client / backend) |
| 3 | Custom photo app background | to add |
| 4 | Dynamic Island (controls, lyrics last row) | to add |
| 5 | Lyrics/artwork background | exists |
| 6 | Rebrand to "Auditive" | user handles logo; label change pending |

## Build reality
- No Android SDK/NDK/Gradle installed here; the app also has C++/NDK audio code. A full APK build on this device is not practical.
- The repo ships GitHub Actions workflows (`.github/workflows/build.yml`, `release.yml`). Builds should run there.
- Source changes can be made and reviewed here; APK is produced by CI or Android Studio.

## First milestone proposal
1. Add email/password + Google sign-in UI to LoginScreen (Google needs OAuth client ID; email/password needs backend or local-only mode).
2. Add custom photo background setting + rendering.
3. Add Dynamic Island overlay.

## Needed from user
- Priority order.
- Google OAuth client ID (package com.lastwave.app or new package + SHA-1) and/or backend (Firebase/Supabase).
- Whether to rename package `com.lastwave.app` -> `com.auditive.app` (large, touches native code/tests).

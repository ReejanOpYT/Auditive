> **Latest: Auditive 6.1** — full source on branch [`auditive-source`](https://github.com/ReejanOpYT/Auditive/tree/auditive-source), APK in the [v6.1 release](https://github.com/ReejanOpYT/Auditive/releases/tag/v6.1).
> This branch keeps the earlier patched-APK notes.

# Auditive — Android Music Streaming App (Patched APK)

**Keywords:** Auditive, Android music player, music streaming, Jetpack Compose, Kotlin, Dynamic Island, lyrics background, artwork background, custom photo background, APK patching, apktool, jadx, MusicPlaybackService, lyrics artwork, rotating background.


> Patched, APK-only build of **Auditive** (`com.auditive.app`, app name "Auditive", versionName `5.0`, versionCode `27`, minSdk 24, targetSdk 35).
> Repo name = app name. **Public.** Credit: **Reejan**. License: **MIT** (see `LICENSE`; original app keeps its own terms).

Auditive is a Jetpack Compose music app. This repo contains a **rebuilt + re-signed** APK, my **smali patches**, **decompiled source**, and the app **package**. Original app APK is not included and was not modified.

---

## Banner

![Auditive banner](docs/banner.svg)

## Preview

> **Preview not auto-generated.** This environment can't read image input, image generation is unavailable here, and no preview images were found on disk. Add real app screenshots manually under `docs/screenshots/` after installing `package/Auditive.apk`. **These are placeholders, not verified screenshots.**

<!-- Preview screenshots -->
![App preview](docs/screenshots/preview.svg)
![Dynamic Island](docs/screenshots/dynamic-island.png)
![Lyrics artwork background](docs/screenshots/lyrics-background.png)
![Custom background](docs/screenshots/custom-background.png)
![Settings](docs/screenshots/settings.png)

- `docs/screenshots/preview.svg` — app preview placeholder (add real screenshot)
- `docs/screenshots/dynamic-island.png` — Dynamic Island (compact/expanded, controls, seek, stop, lyrics row)
- `docs/screenshots/lyrics-background.png` — lyrics view with artwork/logo/thumbnail background
- `docs/screenshots/custom-background.png` — custom photo app background
- `docs/screenshots/settings.png` — Lyrics Background Motion / Rotating Background toggles

*(Send screenshots as files on disk; I can place them, though I can't view images.)*

---

## What this build adds

### Dynamic Island (`com.auditive.app.island.IslandOverlay`, not Android/iOS Dynamic Island)
- **Works on all supported devices:** removed `hasCutout()` gate; any device with **`SYSTEM_ALERT_WINDOW` (Display over other apps)** can show it; app **not** in foreground; a track loaded; playing/paused. `askPerm` prompts once for overlay permission. Styled dark rounded pill. *(Rendering not verified on device; "Spotify-style" not guaranteed.)*
- **Controls:** previous, play/pause (`TOGGLE`), next, **STOP** (`com.auditive.app.playback.STOP`), **duration seek** (`SeekBar` → `seekTo`, current/total time), expand/collapse, volume. Routed to `MusicPlaybackService`. *(Could not confirm on a device which buttons, if any, fail.)*
- **Last-row lyrics scaffold:** `isl_lyrics` single-line row added. **Not wired** to live synced lyrics; last ~5–6 words + animation **not implemented**. (APK-only, obfuscated app; lyrics state not exposed.)

### Lyrics artwork background (already in app, unchanged)
- **Lyrics Background Motion** (`appearance.lyrics_rotating_background`, `lw_lyrics_rotating_background_enabled`): static blurred cover ↔ animated fluid artwork in lyrics.
- **Rotating Background** (`appearance.rotating_background`, `lw_rotating_background_enabled`): artwork in player + lyrics; off = static blurred. Uses **kyant backdrop**. Background = track **artwork / logo / thumbnail**. (+ custom playlist covers.)

### Custom photo background (best-effort, APK-only)
- `CustomBackgroundActivity` one-click picker (`PickVisualMedia`/`OPEN_DOCUMENT`, persistable read), saves URI; `CustomBackground.apply` sets window background; `MainActivity.onResume` re-applies. **Reachable via "Custom Background" launcher — NOT injected into Compose Settings** (no source). **Rendering not guaranteed** (app root may be opaque).

---

## Repo visibility, login, and user-data privacy (requested)
- **Repo is public.** ⚠️ This exposes this README, `LICENSE`, `CREDITS.md`, `docs/`, `patches/`, **`package/Auditive.apk`**, and **`source/`** (jadx-decompiled, obfuscated). Making it public does **not** make the original app source available; original app keeps its own terms. Consider `gh repo edit --visibility private` if that's not intended.
- **"Works without login": NOT verified / not patched.** No app source; original app may or may not require login for some features. This patch does **not** remove any login; can't confirm offline.
- **"User data fully encrypted": NOT implemented / not verified.** APK-only can't add real at-rest encryption (keys, DB, backups) safely. This build does **not** encrypt user data; original `android:allowBackup="true"`. **Not** a security guarantee. Needs app source + key management + on-device testing.

## Single launcher icon (sub-apps moved into app shortcuts)
- Removed separate launcher icons for **Custom Background** and **Import M3U**. One **Auditive** icon remains; long-press it for **static shortcuts** (`res/xml/shortcuts.xml`) to *Custom Background* and *Import M3U*. Controls still reachable; `.m3u` VIEW intents still work. (Shortcuts require a launcher that supports them; not tested on-device.)
- **Login / "firewall" / Google login / cloud-saving songs+playlists: NOT implemented.** APK-only patching cannot add real Google OAuth (needs an OAuth client ID tied to package+signature, Google Play services, and a backend) or a secure firewall. A fake local login would be bypassable and would claim security it doesn't have. The app already stores songs/playlists locally. Needs app source + backend.
## Credits
- **Reejan** — app + this patched build. See `CREDITS.md`.

## Contents
```
Auditive.apk            patched app (root)
package/                app package folder
package/Auditive.apk    app in package/  (patched, verified build+sign, debug-signed, untested on-device)
source/                 decompiled Java (jadx; obfuscated; not original; likely not rebuildable)
patches/                smali/XML patches applied:
  IslandOverlay.smali   island_overlay.xml   island_stop.xml   island_bg.xml
  CustomBackground.smali   CustomBackgroundActivity.smali
docs/screenshots/       (add app previews here)
```

## Build / signing
- Rebuilt with **apktool**; re-signed with **apksigner**; **`apksigner verify` = VERIFIED** (build + signature only).
- **Debug-signed** keystore. **Uninstall existing Auditive first** (different signature → `package conflicts with an existing package`). **Re-sign with your own release keystore for release.** Original release key not available.
- **Not tested on-device.** No image input. No app source provided.

## Honest scope / not guaranteed
- Lyrics row not wired; buttons not confirmed; styling not verified; custom background rendering not guaranteed; decompiled source not rebuildable; **no `ptv` repo** used.

---
<!-- SEO -->
**Topics/tags:** android, android-app, music, music-player, music-streaming, kotlin, jetpack-compose, dynamic-island, lyrics, auditive, apk, apk-patching.

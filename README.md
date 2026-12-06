# Auditive

Patched APK-only build of **Auditive** (`com.auditive.app`), repo name = app name.

## Contents
- `Auditive.apk` — rebuilt + re-signed (debug key), `apksigner verify` = VERIFIED. Untested on-device.
- `patches/` — smali/XML changes applied:
  - `IslandOverlay.smali`, `island_overlay.xml`, `island_stop.xml` — Dynamic Island on all overlay-capable devices (`hasCutout` gate removed); prev/next, play/pause, **STOP** (`com.auditive.app.playback.STOP`), **duration seek** (`SeekBar`→`seekTo`), expand/collapse, volume.
  - `CustomBackground.smali`, `CustomBackgroundActivity.smali` — custom photo background apply + one-click picker (`PickVisualMedia`/`OPEN_DOCUMENT`, persistable read). Picker reachable via "Custom Background" launcher; **not injected into Compose Settings** (no app source).
  - Lyrics artwork/logo/thumbnail background already in app ("Lyrics Background Motion" / "Rotating Background"); unchanged.

## Notes / honesty
- Original `Auditive.apk` untouched; past patched builds removed.
- **No app source provided**, so custom-background can't be placed inside Settings or rendering guaranteed; app root may draw opaque Compose over it.
- **Debug-signed**: uninstall original first (signature conflict); re-sign with your keystore for release.
- Requires `SYSTEM_ALERT_WINDOW` for Dynamic Island; app must be backgrounded; not tested on device; no image input.

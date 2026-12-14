# Auditive

**Auditive** is a music app for Android, made by **Reejan**.

## Features

- YouTube Music streaming and browsing
- Local device audio and offline downloads
- Now-playing **Dynamic Island** overlay: artwork, waveform, seek, like, previous / play-pause / next, repeat, stop and a live lyric line
- Synced lyrics with artwork backgrounds and an app-wide **custom photo background**
- **Listen Together (Jam)**: shared queue, co-host roles and song requester names
- **Email/password account** stored on-device (PBKDF2 hash, no plaintext password) with privacy policy and legal notice
- Material 3 + Liquid Glass interface
- Home-screen widgets, Android Auto, Wear OS companion

## Download

Get the latest APK from **[GitHub Releases](https://github.com/ReejanOpYT/Auditive/releases)**.

The APK is debug-signed: enable "Install unknown apps" for your file manager and uninstall any older copy signed with a different key first. The Dynamic Island needs **Display over other apps**.

## Handles

- **GitHub:** [ReejanOpYT](https://github.com/ReejanOpYT)
- **Discord:** `reejan.exe` (ID `1293127492982407195`)
- **Instagram:** [ik.reejan.exe](https://instagram.com/ik.reejan.exe)

## Build

Requires JDK 17 and the Android SDK.

```bash
./gradlew :app:assembleDebug
```

CI builds the APK with GitHub Actions (`.github/workflows/debug-apk.yml`).

## Privacy

Account data stays on the device: the account database stores the email and a salted PBKDF2 hash only. Songs, playlists and settings are stored locally and move between devices with Backup & Restore. See the in-app **Privacy Policy** and **Legal Notice**.

## License

GPL-3.0. See [LICENSE](LICENSE).

## Credits

Made by **Reejan**.

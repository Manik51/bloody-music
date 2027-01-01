<div align="center">

<img src="docs/assets/banner.png" alt="Bloody Music — free and open-source music player for Android, Android TV, Windows and Linux" width="100%">

# Bloody Music

### Free &amp; open-source music player for Android, Android TV, Windows and Linux

**Stream, download and play your music offline — with synced lyrics, internet radio,
podcasts, playlists, a studio-grade equaliser and a blood-red liquid-glass design.
No ads, no account — just your music.**

[![License: GPL v3](https://img.shields.io/badge/License-GPL--3.0-B71C1C.svg)](LICENSE)
[![Platform](https://img.shields.io/badge/Platform-Android%20%7C%20Android%20TV%20%7C%20Windows%20%7C%20Linux-121216.svg)](#download)
[![Android](https://img.shields.io/badge/Android-8.0%2B%20(API%2026%2B)-3DDC84.svg?logo=android&logoColor=white)](#download)
[![Kotlin](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-7F52FF.svg?logo=kotlin&logoColor=white)](#tech-stack)
[![Version](https://img.shields.io/badge/Version-2.0.27-E53935.svg)](gradle.properties)
[![Build APK](https://github.com/Manik51/bloody-music/actions/workflows/android-apk.yml/badge.svg)](https://github.com/Manik51/bloody-music/actions/workflows/android-apk.yml)
[![GitHub stars](https://img.shields.io/github/stars/Manik51/bloody-music?style=social)](https://github.com/Manik51/bloody-music/stargazers)
[![GitHub issues](https://img.shields.io/github/issues/Manik51/bloody-music)](https://github.com/Manik51/bloody-music/issues)


<div align="center">

<img src="docs/assets/signature.png" alt="Bloody Music signature — white headphones with glossy red drips" width="180">

### ⬇️ Get Bloody Music

[![GitHub Release](https://img.shields.io/badge/GitHub-Release%20APK%20%7C%20Windows%20%7C%20Linux-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Manik51/bloody-music/releases/latest)
[![Orion Store](https://img.shields.io/badge/Orion%20Store-Android%20%7C%20Android%20TV-E53935?style=for-the-badge)](https://github.com/RookieEnough/Orion-Data/issues/6193)
[![IzzyOnDroid](https://img.shields.io/badge/IzzyOnDroid-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://codeberg.org/IzzyOnDroid/repodata/issues/1308)
[![winget](https://img.shields.io/badge/winget-Windows-0078D4?style=for-the-badge&logo=windows&logoColor=white)](https://github.com/microsoft/winget-pkgs/pull/524586)
[![Obtainium](https://img.shields.io/badge/Obtainium-Add%20from%20GitHub-7F52FF?style=for-the-badge)](https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/Manik51/bloody-music)

**Android / Android TV:** GitHub Release APK · Orion Store · IzzyOnDroid · Obtainium  
**Windows:** GitHub Release installer · `winget install Manik51.BloodyMusic`  
**Linux:** GitHub Release .deb / AppImage

</div>

[Download](#download) · [Features](#features) · [Screenshots](#screenshots) ·
[Build from source](#build-from-source) · [FAQ](#faq) · [Contributing](CONTRIBUTING.md)

</div>

---

## What is Bloody Music?

**Bloody Music** is a free, open-source music player and streaming app built with
**Kotlin and Jetpack Compose**. One codebase powers the **Android phone app, the
Android TV app, and the Windows / Linux desktop apps**, so your library, playlists
and sound settings feel the same everywhere.

Search and stream songs, albums, artists and podcasts, download tracks for offline
listening, play your own local files (including **FLAC**), tune in to **internet
radio**, follow **synced lyrics**, and shape the sound with a built-in **equaliser
and Studio effects** — all wrapped in a dark, blood-red, liquid-glass interface with
ambient lighting that follows your album art.

> Bloody Music is an independent open-source project. It is not affiliated with
> YouTube, Google, Spotify, Apple or any other music service mentioned in this
> repository. All trademarks belong to their respective owners.

## Screenshots

| Explore & charts | Now Playing | Music video |
| :---: | :---: | :---: |
| <img src="docs/screenshots/01-explore.jpg" width="220" alt="Bloody Music explore screen with India video charts, languages and top artists"> | <img src="docs/screenshots/02-now-playing.jpg" width="220" alt="Bloody Music now playing screen with full-screen album art and playback controls"> | <img src="docs/screenshots/03-video-player.jpg" width="220" alt="Bloody Music music video player with Song and Video toggle"> |
| **Search — "Hi, I'm Blood"** | **Library** | **Studio equaliser** |
| <img src="docs/screenshots/04-search.jpg" width="220" alt="Bloody Music search screen - Hi, I'm Blood - search songs, artists, lyrics and links"> | <img src="docs/screenshots/05-library.jpg" width="220" alt="Bloody Music library with liked songs, downloads, local files and playlists"> | <img src="docs/screenshots/06-studio.jpg" width="220" alt="Bloody Music Studio with spectrum, bass, clarity, warmth, width and room controls"> |
| **Sound & quality** | **Settings** | **About** |
| <img src="docs/screenshots/07-sound.jpg" width="220" alt="Bloody Music sound settings with master preset, streaming quality and Studio"> | <img src="docs/screenshots/08-settings.jpg" width="220" alt="Bloody Music settings - appearance, player, lyrics, sound, car and library"> | <img src="docs/screenshots/09-about.jpg" width="220" alt="Bloody Music about screen - version 2.0.25, no ads and no account, by Manik"> |

## Features

### 🎧 Listening

- **Stream music &amp; podcasts** — search songs, albums, artists and podcasts, with
  home feed, explore, charts, new releases and recommendations by country/language
- **Offline downloads** — download tracks and albums for offline playback, with
  quality choice, Wi-Fi-only option, download location and parallel downloads
- **Local music player** — play audio files already on your device, FLAC included,
  organised alongside your streamed library
- **Internet radio** — live stations from around the world, plus your own custom
  station name/address
- **Free FLAC music** — concerts and albums section for lossless listening
- **Your own music server** — connect Navidrome, Gonic, Ampache and other
  Subsonic-compatible servers; files play as they are, lossless included
- **Queue, radio stations &amp; automix** — play next, add to queue, start an endless
  station from any song, shuffle liked songs or downloads

### 📝 Lyrics &amp; library

- **Synced lyrics** in the player and in media controls / notifications, with size
  and timing-offset controls
- **Multi-script lyrics** — original script, Latin transliteration, or both
  (Hindi, Punjabi, Urdu, Korean, Russian, Greek, Tamil and more)
- **Playlists &amp; liked songs** — create, rename, reorder and download playlists;
  follow artists, keep albums and podcasts in your library
- **Bring your music** — import playlists and liked songs from Spotify, Apple
  Music, YouTube Music, Deezer, Tidal or a file
- **Backup &amp; restore** — likes, playlists, listening history and settings in one
  backup file; listening statistics ("In numbers") and a listening diary

### 🔊 Studio sound

- **10-band equaliser** with presets, fine parametric bands and AutoEq headphone
  correction curves
- **Sound shaping** — bass, clarity, warmth, stereo width, room/reverb and mood
  remixes (Slowed, Nightcore, Concert, Vinyl, Club and more)
- **Speed &amp; pitch control**, **crossfade** (0–12 s), gapless album playback and
  loudness levelling
- **Quality control** — separate streaming quality for Wi-Fi and mobile data, and a
  separate download quality

### 📱 Every screen you own

- **Android phone &amp; tablet** — liquid-glass UI, ambient album-art lighting,
  home-screen widget, lock-screen player, picture-in-picture mini player,
  sleep timer and app shortcuts
- **Android TV** — dedicated TV build with remote-friendly navigation
- **Windows &amp; Linux desktop** — native desktop app with sidebar library,
  keyboard shortcuts, media keys and voice search (optional voice pack)
- **Android Auto &amp; car mode**, Bluetooth car-audio detection, and **casting** to
  Chromecast / TV / speakers on your home network

### 🎨 Design &amp; personalisation

- **Blood identity** — blood-red accent (`#E53935` / `#B71C1C`) on an obsidian dark
  theme, liquid-glass cards and frosted panels
- Accent colours, themes, fonts (Inter, Manrope, Poppins, Outfit, DM Sans,
  Plus Jakarta Sans, Figtree, Literata, JetBrains Mono), layout and language options
- Animated splash/opening, living background and album-art ambient lighting

### 🔒 Privacy &amp; freedom

- **Free and open source** under the GPL-3.0 licence — inspect, build and modify it
- **No ads and no account** — listening history is counted on your device only; your library, likes and history live
  on your device, with backup/export under your control
- Server passwords stay on the device; clear listening history or playback cache
  any time from Settings

## Download

| Platform | Status | Requirement |
| --- | --- | --- |
| 📱 Android phone / tablet | ✅ **Available** — APK in [Releases](https://github.com/Manik51/bloody-music/releases) | Android 8.0+ (API 26+) |
| 📺 Android TV | ✅ **Available** — TV APK in [Releases](https://github.com/Manik51/bloody-music/releases) | Android TV, API 26+ |
| 🪟 Windows | ✅ **Available** — installer + portable ZIP in [Releases](https://github.com/Manik51/bloody-music/releases) | Windows x64 & ARM64 |
| 🐧 Linux | ✅ **Available** — .deb + AppImage in [Releases](https://github.com/Manik51/bloody-music/releases) | Linux x64 |

Download the Android phone/TV APKs, Windows installer/portable ZIP,
Linux .deb/AppImage and the full source code from the
[**Releases**](https://github.com/Manik51/bloody-music/releases) page — every
release also carries GitHub's automatic **Source code (zip / tar.gz)**
archives and a `SHA256SUMS.txt` checksum file. Developers can also build any platform from source, see
[Build from source](#build-from-source).

> Installing an APK from outside an app store: Android will ask you to allow
> installs from your browser/files app once. Only download Bloody Music from this
> repository's Releases page.

## Build from source

Requirements: **JDK 21**, Android SDK (for the Android app), and Git.

```bash
git clone https://github.com/Manik51/bloody-music.git
cd bloody-music

# Android phone release APK
./gradlew :android:assemblePhoneRelease
# → android/build/outputs/apk/phone/release/*.apk

# Android TV release APK
./gradlew :android:assembleTvRelease

# Desktop app (Windows / Linux) — no Android SDK needed
./gradlew -Pdesktop :desktop:run
```

The current version is defined in [`gradle.properties`](gradle.properties)
(`app.version` / `app.code`). Release signing uses an optional
`keystore/keystore.properties` file (never committed); without it, release builds
fall back to the debug signing key for local testing.

## Tech stack

| Area | Technology |
| --- | --- |
| Language | Kotlin |
| UI | Jetpack Compose (Android) · Compose Multiplatform (desktop) |
| Playback | AndroidX Media3 / ExoPlayer, FFmpeg (desktop &amp; sound) |
| Streaming sources | NewPipe Extractor, yt-dlp (Android), Radio Browser |
| Images / network | Coil, OkHttp (DNS-over-HTTPS) |
| Data | Kotlinx Serialization, coroutines |
| Min / target SDK | API 26 (Android 8.0) / API 36 |
| Package IDs | `app.bloodymusic.player` (phone) · `app.bloodymusic.tv` (TV) |
| CI | GitHub Actions — APK, Android packages, desktop, PR tests |

## Project structure

```text
bloody-music/
├── android/            # Android phone + Android TV app (flavours: phone, tv)
├── desktop/            # Windows / Linux desktop app (+ Rust voice helper)
├── shared/             # Shared Kotlin/Compose UI, audio, data and cast code
│   ├── src/app/bbmplay/
│   │   ├── audio/      # Player, equaliser/DSP, automix, lyrics sync
│   │   ├── cast/       # Chromecast / home-network casting
│   │   ├── data/       # Library, downloads, lyrics, radio, import, sources
│   │   └── ui/         # Screens: Home, Explore, Library, Player, Studio…
│   └── res/            # Shared fonts and resources
├── docs/
│   ├── assets/         # Logo and banner used by this README
│   └── screenshots/    # App screenshots for README / store listings
├── packaging/          # Desktop packaging (Windows installer, .deb, AppImage)
├── licences/           # Third-party licence texts shipped with the app
├── .github/workflows/  # CI: Android APK, packages, desktop, PR tests
├── LICENSE             # GPL-3.0
└── SECURITY.md         # How to report a vulnerability
```

## FAQ

**Is Bloody Music free?**
Yes. Bloody Music is free and open-source software under the GPL-3.0 licence.

**Can I listen offline?**
Yes. Download songs, albums and playlists inside the app and play them without a
network connection. Your own local files always work offline.

**Does it work on Android TV?**
Yes — there is a dedicated `tv` build with remote-friendly navigation, separate
from the phone build.

**Is there a Windows or Linux version?**
Yes. The same codebase builds a desktop app for Windows (x64/ARM64) and Linux (x64).

**Do I need an account?**
No account is needed to start listening. Your likes, playlists and history are
stored on your device and can be backed up to a file.

**Can I import my playlists from Spotify / Apple Music / YouTube Music?**
Yes — use **Bring your music** in the app to import playlists and liked songs from
Spotify, Apple Music, YouTube Music, Deezer, Tidal or a file.

**Does it support FLAC and lossless audio?**
Yes, for local files, free FLAC concerts/albums and your own Subsonic/Navidrome
server. Streamed quality depends on what the source provides.

**What Android version do I need?**
Android 8.0 (API 26) or newer.

## Contributing

Bug reports, feature ideas and pull requests are welcome. Please read
[CONTRIBUTING.md](CONTRIBUTING.md) first, and use the
[issue templates](https://github.com/Manik51/bloody-music/issues/new/choose) so
reports include the version, platform and steps to reproduce.

For security issues, please follow [SECURITY.md](SECURITY.md) instead of opening a
public issue.

## Licence

Licensed under the **GNU General Public License v3.0** — see [LICENSE](LICENSE).
Third-party open-source components and their notices are listed in
[`licences/LICENCES.txt`](licences/LICENCES.txt).

<sub>Based on the open-source [1-wave](https://github.com/xskysharma/1-wave) player by xskysharma, under GPL-3.0.</sub>

---

<div align="center">

**Bloody Music — stream it, download it, own your sound.** 🩸🎵

Made by **Manik** — [@Manik51 on GitHub](https://github.com/Manik51) · [@manik51 on X](https://x.com/manik51) ·
[Report a bug](https://github.com/Manik51/bloody-music/issues/new?template=bug_report.yml) ·
[Request a feature](https://github.com/Manik51/bloody-music/issues/new?template=feature_request.yml)

</div>

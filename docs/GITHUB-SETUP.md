# GitHub repository setup — Bloody Music

One-time settings that cannot be committed as files. Do them in this order
after pushing the SEO branch to `main`.

## 1. About (description + keywords)

Repo page → ⚙️ next to **About** (right sidebar):

- **Description:**
  `Bloody Music — free & open-source music player for Android, Android TV, Windows & Linux. Stream, download offline, synced lyrics, internet radio, podcasts, FLAC and a studio equaliser. No ads, no account. Kotlin & Jetpack Compose.`
- **Website:** leave empty until there is a landing page
- **Topics (keywords):**
  `android` `music-player` `youtube-music` `kotlin` `jetpack-compose`
  `compose-multiplatform` `android-tv` `offline-music` `lyrics`
  `internet-radio` `podcast` `flac` `exoplayer` `material3`
  `open-source` `music-streaming` `equalizer` `gpl-3`
- Tick **Releases** and **Packages** off; keep **Deployments** off.

## 2. Social preview image

Settings → General → **Social preview** → Upload `docs/assets/banner.png`
(1280×640). This is the image shown when the repo link is shared.

## 3. Release with APK + source code

Actions → **Release Bloody Music** → Run workflow → version `v2.0.25`
(or push the tag `v2.0.25`). The workflow builds the phone APK and publishes
a Release containing:

- `BloodyMusic-v2.0.25-android-phone.apk`
- Source code (zip) and Source code (tar.gz) — added automatically by GitHub

Android TV, Windows and Linux stay **Coming soon** in the README until their
builds are tested and packaged as Bloody Music (desktop packaging still
carries the upstream 1-wave name).

## 4. Repository settings worth turning on

- Settings → General → Features: **Issues** on, **Discussions** optional,
  **Wiki** off, **Projects** off
- Settings → Code security: **Private vulnerability reporting** on
  (SECURITY.md links to it), Dependabot alerts on
- Settings → Branches: protect `main` once releases are flowing

# Contributing to Bloody Music

Thanks for helping make Bloody Music better. Bug reports, feature ideas,
translations, documentation fixes and code are all welcome.

## Before you start

- Search [existing issues](https://github.com/Manik51/bloody-music/issues) first —
  your bug or idea may already be tracked.
- For security vulnerabilities, follow [SECURITY.md](SECURITY.md); do not open a
  public issue.
- Bloody Music is built on the open-source
  [1-wave](https://github.com/xskysharma/1-wave) player. Keep upstream copyright
  and licence notices intact in every change (GPL-3.0).

## Report a bug

Use the [bug report template](https://github.com/Manik51/bloody-music/issues/new?template=bug_report.yml)
and include: app version, platform (Android phone / Android TV / Windows / Linux),
device and OS version, exact steps to reproduce, and what you expected vs. what
happened. Remove passwords, tokens and personal data from logs and screenshots.

## Request a feature

Use the [feature request template](https://github.com/Manik51/bloody-music/issues/new?template=feature_request.yml).
Describe the problem first, then the solution you imagine.

## Build and test

Requirements: JDK 21 and (for Android) the Android SDK.

```bash
git clone https://github.com/Manik51/bloody-music.git
cd bloody-music

./gradlew :android:assemblePhoneRelease   # Android phone APK
./gradlew :android:assembleTvRelease      # Android TV APK
./gradlew -Pdesktop :desktop:run          # Desktop app, no Android SDK needed
```

## Pull requests

1. Fork the repository and create a branch: `git checkout -b fix/short-description`
2. Keep the change focused; match the existing Kotlin/Compose code style.
3. Test on the platform you touched (phone, TV or desktop) and say how in the PR.
4. Open the pull request against `main` and fill in the PR template.

By contributing, you agree that your contribution is licensed under the
[GPL-3.0](LICENSE), the same licence as the project.

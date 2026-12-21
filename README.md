# Showreel

[![CI](https://github.com/adam-stott-dev/showreel/actions/workflows/ci.yml/badge.svg)](https://github.com/adam-stott-dev/showreel/actions/workflows/ci.yml)
[![Release](https://github.com/adam-stott-dev/showreel/actions/workflows/release.yml/badge.svg)](https://github.com/adam-stott-dev/showreel/releases/latest)
[![Docs](https://img.shields.io/badge/docs-GitHub%20Pages-red)](https://adam-stott-dev.github.io/showreel/)

**Custom channels for the Android TV home screen.**

Showreel publishes your own content rows to the TV home screen, built from sources you choose:
your Trakt watchlist, TMDB trending in the UK, or a hand-picked list. Each card opens the title in
the right streaming app (Netflix, Prime Video, Disney+, BBC iPlayer, YouTube, Plex and more), and
falls back to search or the app itself when an exact link isn't possible.

The primary target is [Projectivy Launcher](https://play.google.com/store/apps/details?id=com.spocky.projengmenu).
The stock Android TV home screen should also work. Google TV's home screen is out of scope.

> **Status:** early prototype. The app builds, installs and ships through CI; channel publishing
> is being built in milestone 1. See the [roadmap](docs/development/roadmap.md).

## Install

Showreel is sideloaded, not on the Play Store. Grab the latest APK from
[Releases](https://github.com/adam-stott-dev/showreel/releases/latest), then:

```sh
adb connect <tv-ip>:5555
adb install -r showreel-*.apk
```

Full steps: [Install on your TV](https://adam-stott-dev.github.io/showreel/getting-started/install/).

## How it works

```
Sources ──> List engine ──> Deep link resolver ──> Channel publisher ──> TvProvider
(Trakt,     (filters,       (title + service ──>   (create/update
 TMDB,       sorting,        intent URI, with       channels and
 custom)     limits)         fallbacks)             programmes)
```

A periodic WorkManager job rebuilds every channel. More in the
[architecture docs](https://adam-stott-dev.github.io/showreel/architecture/overview/).

## Develop

Requirements: Android Studio (or the Android SDK), JDK 17+, and an Android TV emulator or a TV with
network debugging on.

```sh
cp local.properties.example local.properties   # sdk.dir and API keys, never committed
./gradlew installDebug                           # build and install the debug app
./gradlew spotlessApply                          # format
./gradlew spotlessCheck lintDebug testDebugUnitTest assembleDebug   # what CI runs
```

| Path | What's there |
|---|---|
| `app/` | The Android TV app (Kotlin, Compose for TV, `androidx.tvprovider`, WorkManager) |
| `gradle/libs.versions.toml` | All dependency versions, kept current by Renovate |
| `docs/` | The documentation site, published to GitHub Pages |
| `.github/workflows/` | CI, release and docs pipelines |

## CI and releases

- **Pull requests** run formatting, Android lint, unit tests and a debug build, and upload the debug APK.
- **Every merge to `main`** publishes a signed release APK as a GitHub Release (`v0.1.<run>`).
- **Docs changes on `main`** redeploy the GitHub Pages site.
- **Renovate** opens weekly dependency PRs; minor and patch updates auto-merge once CI is green.

Signing keys and API keys live in repository secrets. See
[CI and releases](https://adam-stott-dev.github.io/showreel/development/releasing/) for the list.

## Data sources

This product uses the TMDB API but is not endorsed or certified by TMDB. Trakt data is used under
Trakt's API terms. Showreel is a personal project and isn't affiliated with any streaming service.

# CI and releases

## Workflows

| Workflow | Runs on | Does |
|---|---|---|
| `ci.yml` | Every pull request | `spotlessCheck`, Android lint, unit tests, debug APK (uploaded as an artifact), docs build |
| `release.yml` | Push to `main` | Signed release APK published as a GitHub Release `v0.1.<run>` |
| `docs.yml` | Push to `main` touching `docs/` | Publishes this site to GitHub Pages |
| `validate-wrapper.yml` | PRs touching the Gradle wrapper | Checks the wrapper JAR is genuine |

Renovate keeps dependencies current. Every Renovate PR, majors included, squash-merges itself
once the required checks pass. A failing build leaves the PR open for a look.
Each of those merges also cuts a new release.

## Branch rules on `main`

- Changes land through pull requests (squash merge only)
- The **Build, lint and test** and **Docs build** checks must pass
- No force pushes or deletion, linear history

The rules are kept in [`.github/rulesets/main.json`](https://github.com/adam-stott-dev/showreel/blob/main/.github/rulesets/main.json).
Apply them under **Settings → Rules → Rulesets → New ruleset → Import a ruleset**, or with:

```sh
gh api -X POST repos/adam-stott-dev/showreel/rulesets --input .github/rulesets/main.json
```

## Release signing

The release workflow needs these repository secrets. Without the keystore it builds nothing and
logs a warning instead of failing.

| Secret | Value |
|---|---|
| `SIGNING_KEYSTORE_BASE64` | The keystore file, base64-encoded |
| `SIGNING_STORE_PASSWORD` | Keystore password |
| `SIGNING_KEY_ALIAS` | Key alias |
| `SIGNING_KEY_PASSWORD` | Key password |
| `TMDB_API_KEY` | TMDB API key (optional until the TMDB source lands) |
| `TRAKT_CLIENT_ID` | Trakt client ID (optional until the Trakt source lands) |

Create a keystore once and keep a backup. Losing it means uninstalling the app to upgrade.

```sh
keytool -genkeypair -v -keystore showreel-release.jks -alias showreel \
  -keyalg RSA -keysize 4096 -validity 10000
base64 -w0 showreel-release.jks   # paste into SIGNING_KEYSTORE_BASE64
```

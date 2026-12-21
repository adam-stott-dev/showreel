# Local setup

## Requirements

- Android Studio (latest stable) or the Android SDK command-line tools
- JDK 17 or newer
- An Android TV emulator image, and optionally a real TV on the same network

## Build

```sh
cp local.properties.example local.properties   # then fill in sdk.dir and API keys
./gradlew assembleDebug
./gradlew installDebug                           # onto the connected emulator or TV
```

## Useful commands

| Task | Command |
|---|---|
| Format code | `./gradlew spotlessApply` |
| Lint, tests, build (what CI runs) | `./gradlew spotlessCheck lintDebug testDebugUnitTest assembleDebug` |
| Connect to the TV | `adb connect <tv-ip>:5555` |
| Fire the install broadcast | `adb shell am broadcast -a android.media.tv.action.INITIALIZE_PROGRAMS -n dev.adamstott.showreel.debug/dev.adamstott.showreel.channels.RunOnInstallReceiver` |

## Docs

```sh
python -m venv .venv && . .venv/bin/activate
pip install -r docs/requirements.txt
mkdocs serve
```

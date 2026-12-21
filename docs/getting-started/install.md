# Install on your TV

Showreel is sideloaded. It is not on the Play Store.

1. On the TV, turn on **Developer options** and **USB/network debugging**.
2. Find the TV's IP address under **Settings → Network**.
3. Download the latest `showreel-*.apk` from
   [GitHub Releases](https://github.com/adam-stott-dev/showreel/releases/latest).
4. Install it over the network:

    ```sh
    adb connect <tv-ip>:5555
    adb install -r showreel-*.apk
    ```

Every merge to `main` publishes a new release with a higher version code, so
`adb install -r` upgrades in place and keeps your channels.

!!! warning
    Releases are signed with the project's release key. A debug build (from CI artifacts or
    Android Studio) installs alongside it as `dev.adamstott.showreel.debug`.

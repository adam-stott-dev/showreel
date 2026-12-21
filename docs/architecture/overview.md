# Architecture overview

```
Sources ──> List engine ──> Deep link resolver ──> Channel publisher ──> TvProvider
```

| Part | Responsibility |
|---|---|
| **Source** | Returns `List<MediaItem>`: title, type, year, poster/backdrop URLs, TMDB ID, provider info |
| **ChannelDefinition** | Name, logo, source config, filters, card aspect ratio, max items, refresh interval |
| **List engine** | Applies filters such as genre, runtime and "only my services" |
| **Deep link resolver** | Maps `(MediaItem, Service)` to an intent, with fallbacks |
| **Channel publisher** | Syncs each definition to TvProvider, inserting, updating or deleting programmes by stable ID |
| **RefreshWorker** | Periodic WorkManager job that rebuilds every channel |

## Platform constraints

- Channels are `TYPE_PREVIEW` with an opaque 80dp × 80dp logo.
- Writing channels needs `com.android.providers.tv.permission.WRITE_EPG_DATA`.
- Only the first channel is shown automatically. Others need
  `TvContractCompat.requestChannelBrowsable()`, called while the app is in the foreground.
- `android.media.tv.action.INITIALIZE_PROGRAMS` is handled by `RunOnInstallReceiver`, so the
  default channel appears before the app is first opened.
- Apps cannot read other apps' channels.

## Tech stack

Kotlin, minSdk 26, Jetpack Compose for TV, `androidx.tvprovider`, WorkManager,
kotlinx.serialization. Versions live in `gradle/libs.versions.toml`.

# Sources

Each source is self-contained, so adding one doesn't touch the others.

| Source | Used for | Notes |
|---|---|---|
| Trakt | Watchlist, up next, custom lists, history | OAuth device-code flow, which suits a TV |
| TMDB | Metadata, images, trending, new releases, UK watch providers | Free API key, attribution required |
| Custom lists | Hand-picked titles | Stored locally first, later synced from a web config page |

TMDB says *which* service has a title, but not that service's own ID for it. This is the main
open problem for exact deep links.

## API keys

Keys go in `local.properties` (git-ignored) and reach the app through `BuildConfig`.
In CI they come from repository secrets. See [local setup](../development/setup.md).

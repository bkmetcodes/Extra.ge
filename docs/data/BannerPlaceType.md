# BannerPlaceType

Where a banner place is shown. The backend sends it as a number.

The response classes read the value as `Int?`, and the mappers convert it with `fromInt`. A `null` or unknown value gives `NONE` instead of failing the whole response.

| Value | `BannerPlaceType` |
|---|---|
| `-1` | `NONE` |
| `1` | `WEB` |
| `2` | `MOBILE` |
| `3` | `RIBBON` |
| `4` | `EXPRESS` |

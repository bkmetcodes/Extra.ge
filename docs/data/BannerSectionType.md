# BannerSectionType

The section a banner place belongs to. The backend sends it as a number.

The response classes read the value as `Int?`, and the mappers convert it with `fromInt`. A `null` or unknown value gives `NONE` instead of failing the whole response.

| Value | `BannerSectionType` |
|---|---|
| `-1` | `NONE` |
| `1` | `HERO` |
| `7` | `HORIZONTAL` |

The backend also sends values outside the enum, such as `2` and `3150`. They become `NONE`.

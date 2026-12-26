# GET `/api/banners/details`

Part of the [Marketing API](../MarketingApi.md).

Returns the banners of one banner place.

## Request

`GET https://marketing.${AppEnvironment.domain}/api/banners/details`

| Query parameter | Type | Meaning |
|---|---|---|
| `BannerPlaceId` | `Int` | The banner place to load |

No headers, no body, and no auth token: the endpoint is public.

## Response

```jsonc
{
  "data": {
    "bannerPlaceId": 1,              // Int?
    "bannerPlaceKind": 1,            // Int?
    "bannerPlaceName": "…",          // String?
    "bannerName": "Hero Banner",     // String?
    "bannerPlaceType": 2,            // Int?: see Banner place types
    "ownerLink": "…",                // String?
    "section": 1,                    // Int?: see Banner section types
    "banners": [
      {
        "bannerId": 1,               // Int?
        "name": "…",                 // String?
        "bannerDescription": "…",    // String?
        "labelDescription": "…",     // String?
        "fileName": "….jpg",         // String?
        "url": "https://…",          // String?
        "urlWebp": "https://…",      // String?
        "link": "/static/…",         // String?
        "ribbonColor": "6B2CF5",     // String?
        "sortIndex": 1,              // Int?
        "isActive": true,            // Boolean?
        "isHero": true,              // Boolean?
        "status": 1,                 // Int?
        "startDate": "…",            // String?
        "endDate": "…"               // String?
      }
    ]
  }
}
```

Any field can be null or missing.

### Banner place

The fields of `data`:

| Field | Type | Meaning |
|---|---|---|
| `bannerPlaceId` | `Int?` | ID of the banner place |
| `bannerPlaceKind` | `Int?` | TBD |
| `bannerPlaceName` | `String?` | Name of the banner place |
| `bannerName` | `String?` | Name of the banner place, as returned in production |
| `bannerPlaceType` | `Int?` | [Banner place type](#banner-place-types) |
| `ownerLink` | `String?` | TBD |
| `section` | `Int?` | [Banner section type](#banner-section-types) |
| `banners` | `List<Banner?>?` | The [banners](#banner) of the place |

### Banner

The fields of each item in `banners`:

| Field | Type | Meaning |
|---|---|---|
| `bannerId` | `Int?` | ID of the banner |
| `name` | `String?` | Name of the banner |
| `bannerDescription` | `String?` | Description of the banner |
| `labelDescription` | `String?` | TBD |
| `fileName` | `String?` | File name of the image |
| `url` | `String?` | Image URL |
| `urlWebp` | `String?` | URL of the same image in WebP |
| `link` | `String?` | Target of the banner: a path on the Extra.ge website, such as `/static/new-sellers`, `/seller/{slug}/{id}` or `/become-seller` |
| `ribbonColor` | `String?` | Ribbon background colour, hex without `#` |
| `sortIndex` | `Int?` | Position of the banner in the place |
| `isActive` | `Boolean?` | Whether the banner is active |
| `isHero` | `Boolean?` | Whether the banner is a hero banner |
| `status` | `Int?` | TBD |
| `startDate` | `String?` | Start date of the banner. Format TBD |
| `endDate` | `String?` | End date of the banner. Format TBD |

- Banners are shown in the order they are returned.
- The image is loaded from `urlWebp`, or from `url` when `urlWebp` is null or blank.

### Banner place types

`bannerPlaceType` becomes a `BannerPlaceType`:

| Value | `BannerPlaceType` |
|---|---|
| `-1` | `None` |
| `1` | `Web` |
| `2` | `Mobile` |
| `3` | `Ribbon` |
| `4` | `Express` |

### Banner section types

`section` becomes a `BannerSectionType`:

| Value | `BannerSectionType` |
|---|---|
| `-1` | `None` |
| `1` | `Hero` |
| `7` | `Horizontal` |

## Failure handling

`MarketingApi.getBanners(bannerPlaceId)` returns `BannersResponseDto`, or `null` instead of throwing on an HTTP error, a network error, a timeout or malformed JSON.

| Case | Result |
|---|---|
| The call returns `null` | No banners |
| `data` is null or missing. The backend answers 200 with `"data": null` for an unknown banner place | No banners |
| `banners` is null, missing or empty | No banners |
| A banner is null, or both its `urlWebp` and `url` are null or blank | The banner is skipped |
| `link` is null or blank | The banner is shown, but is not tappable |
| `bannerPlaceType` or `section` is null or any other value | `None` |
| Any other field is null or missing | Passed on as `null` |

Each case above is covered by a unit test.

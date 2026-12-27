# GET `/api/banners/bannerplaces`

Part of the [Marketing API](../MarketingApi.md).

Returns all banner places, each with its banners.

## Request

`GET https://marketing.${AppEnvironment.domain}/api/banners/bannerplaces`

No path or query parameters, no headers, no body, and no auth token: the endpoint is public.

## Response

```jsonc
{
  "data": [
    {
      "bannerPlaceId": 1,              // Int?
      "bannerPlaceKind": 1,            // Int?
      "bannerPlaceName": "…",          // String?
      "bannerPlaceType": 2,            // Int?: -1 or 1 to 4
      "ownerLink": "…",                // String?
      "section": 1,                    // Int?: -1, 1, 7 or other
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
  ]
}
```

Any field can be null or missing.

### Banner place

The fields of each item in `data`:

| Field | Type | Meaning |
|---|---|---|
| `bannerPlaceId` | `Int?` | ID of the banner place |
| `bannerPlaceKind` | `Int?` | TBD |
| `bannerPlaceName` | `String?` | Name of the banner place. Not unique |
| `bannerPlaceType` | `Int?` | [`BannerPlaceType`](../../data/BannerPlaceType.md) |
| `ownerLink` | `String?` | TBD |
| `section` | `Int?` | [`BannerSectionType`](../../data/BannerSectionType.md) |
| `banners` | `List<Banner?>?` | The [banners](#banner) of the place. Often empty |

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

## Failure handling

`MarketingApi.getAllBanners()` returns `BannerPlacesResponseDto`, or `null` instead of throwing on an HTTP error, a network error, a timeout or malformed JSON.

| Case | Result |
|---|---|
| The call returns `null` | No banner places |
| `data` is null, missing or empty | No banner places |
| A banner place is null | It is skipped |
| `banners` is null, missing or empty | The place has no banners |
| A banner is null, or both its `urlWebp` and `url` are null or blank | The banner is skipped |
| `link` is null or blank | The banner is shown, but is not tappable |
| `bannerPlaceType` or `section` is null or an unknown value | `NONE` |
| Any other field is null or missing | Passed on as `null` |

Each case above is covered by a unit test.

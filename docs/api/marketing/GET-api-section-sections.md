# GET `/api/section/sections`

Part of the [Marketing API](../MarketingApi.md).

Returns the list of dynamic sections: their type, order and boxes. Used by the [Home screen](../../screens/HomeScreen.md#dynamic-sections).

## Request

`GET https://marketing.${AppEnvironment.domain}/api/section/sections`

No path or query parameters, no headers, no body, and no auth token: the endpoint is public.

## Response

```jsonc
{
  "data": [
    {
      "id": 1,                     // Int?
      "sectionId": 0,              // Int?
      "sectionName": "…",          // String?
      "groupName": "…",            // String?
      "sortIndex": 1,              // Int?
      "boxType": 2,                // Int?: 1 to 7
      "productProvider": 1,        // Int?: 1
      "productSource": 3,          // Int?: 1 to 3
      "categoryId": 1,             // Int?
      "categorySlug": "…",         // String?
      "categoryOriginalSlug": "…", // String?
      "setLink": "…",              // String?
      "mobileUrl": "…",            // String?
      "mobileFileName": "…",       // String?
      "webFileName": "…",          // String?
      "mobileBannerPlaceId": 1,    // Int?
      "webBannerPlaceId": 1,       // Int?
      "hasBasket": true,           // Boolean?
      "hasWishlist": true,         // Boolean?
      "boxes": [
        {
          "id": 1,                 // Int?
          "sortIndex": 1,          // Int?
          "boxName": "…",          // String?
          "comboBoxType": 2,       // Int?: 1 or 2
          "brandId": 1,            // Int?
          "categoryId": 1,         // Int?
          "categorySlug": "…",     // String?
          "setLink": "…",          // String?
          "sellerId": 1,           // Int?
          "isOnSale": true,        // Boolean?
          "hasBasket": true,       // Boolean?
          "hasWishlist": true      // Boolean?
        }
      ]
    }
  ]
}
```

These fields become [section types](../../data/SectionTypes.md):

| Field | Type |
|---|---|
| `boxType` | [`BoxType`](../../data/SectionTypes.md#boxtype) |
| `comboBoxType` | [`ComboBoxType`](../../data/SectionTypes.md#comboboxtype) |
| `productProvider` | [`ProductProvider`](../../data/SectionTypes.md#productprovider) |
| `productSource` | [`ProductSource`](../../data/SectionTypes.md#productsource) |

## Failure handling

`MarketingApi.getSections()` returns `SectionsResponseDto`, or `null` instead of throwing on:

- an HTTP error (404, 5xx…), a network error or a timeout
- a body that is not valid JSON or has an unexpected shape (wrong types)

| Case | Result |
|---|---|
| `data` is null, missing or empty | There are no sections |
| A section or a box is null | It is skipped |
| `boxes` is null or missing | The section has no boxes |
| `boxType`, `comboBoxType`, `productProvider` or `productSource` is null or an unknown value | `null` |
| Any other field is null or missing | Passed on as `null` |

Each case above is covered by a unit test.

# POST `/search/sellers`

Part of the [Mercury API](../MercuryApi.md).

Returns the sellers, filtered by the start of their name, a category or a search text.

## Request

**Auth:** TBD

`POST https://mercury.${AppEnvironment.domain}/search/sellers`

```jsonc
{
  "merchantNameStartsWith": "A", // String?
  "categoryId": 1,               // Int?
  "searchText": "…"              // String?
}
```

| Field | Type | Meaning |
|---|---|---|
| `merchantNameStartsWith` | `String?` | Only sellers whose name starts with this text. `null`: no filter |
| `categoryId` | `Int?` | Only sellers in this category. `null`: no filter |
| `searchText` | `String?` | Only sellers with offers that match this search. `null`: no filter |

## Response

A JSON array.

```jsonc
[
  {
    "merchantId": 1,                       // Int?
    "slug": "…",                           // String?
    "commercialTitleEng": "…",             // String?
    "commercialTitleEngFirstLetter": "A"   // String?
  }
]
```

| Field | Type | Meaning |
|---|---|---|
| `merchantId` | `Int?` | ID of the seller |
| `slug` | `String?` | Slug of the seller |
| `commercialTitleEng` | `String?` | Name of the seller, in English |
| `commercialTitleEngFirstLetter` | `String?` | First letter of `commercialTitleEng`, to group the sellers alphabetically |

## Failure handling

`MercuryApi.getMerchants(request)` returns the sellers, or `null` instead of throwing on an HTTP error, a network error, a timeout or malformed JSON.

| Case | Result |
|---|---|
| The call returns `null` | No sellers |
| The array is empty | No sellers |
| A seller is null, or has no `merchantId` or `commercialTitleEng` | The seller is skipped |
| `commercialTitleEngFirstLetter` is null or blank | The first letter of `commercialTitleEng` |
| Any other field is null or missing | Passed on as `null` |

Each case above is covered by a unit test.

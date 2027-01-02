# POST `/search/brands`

Part of the [Mercury API](../MercuryApi.md).

Returns the brands, filtered by the start of their name or a search text.

## Request

**Auth:** TBD

`POST https://mercury.${AppEnvironment.domain}/search/brands`

```jsonc
{
  "brandNameStartsWith": "", // String
  "searchText": ""           // String
}
```

| Field | Type | Meaning |
|---|---|---|
| `brandNameStartsWith` | `String` | Only brands whose name starts with this text. Empty: no filter |
| `searchText` | `String` | Only brands with offers that match this search. Empty: no filter |

## Response

A JSON array.

```jsonc
[
  {
    "brandId": 1,           // Int?
    "name": "…",            // String?
    "nameFirstLetter": "A"  // String?
  }
]
```

| Field | Type | Meaning |
|---|---|---|
| `brandId` | `Int?` | ID of the brand |
| `name` | `String?` | Name of the brand |
| `nameFirstLetter` | `String?` | First letter of `name`, to group the brands alphabetically |

## Failure handling

`MercuryApi.getBrands(request)` returns the brands, or `null` instead of throwing on an HTTP error, a network error, a timeout or malformed JSON.

| Case | Result |
|---|---|
| The call returns `null` | No brands |
| The array is empty | No brands |
| A brand is null, or has no `brandId` or `name` | The brand is skipped |
| `nameFirstLetter` is null or blank | The first letter of `name` |

Each case above is covered by a unit test.

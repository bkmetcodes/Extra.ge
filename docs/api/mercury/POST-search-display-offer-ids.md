# POST `/search/display-offer-ids`

Part of the [Mercury API](../MercuryApi.md).

Returns the offer IDs of a brand, set or category section.

## Request

**Auth:** TBD

`POST https://mercury.${AppEnvironment.domain}/search/display-offer-ids`

```jsonc
{
  "productSource": 3,  // Int
  "ids": [
    {
      "id": 1,           // Int
      "sellerId": 1,     // Int?
      "isOnSale": true   // Boolean?
    }
  ],
  "pageSize": 10,      // Int
  "sortBy": 4          // Int
}
```

| Field | Type | Meaning |
|---|---|---|
| `productSource` | `Int` | [`ProductSource`](../../data/SectionTypes.md#productsource): what the `ids` are |
| `ids` | `List` | The brands, sets or categories to load |
| `ids[].id` | `Int` | ID of the brand, set or category |
| `ids[].sellerId` | `Int?` | TBD: only offers of this seller. Left out when `null` |
| `ids[].isOnSale` | `Boolean?` | TBD: only offers on sale. Left out when `null` |
| `pageSize` | `Int` | The most offer IDs to return |
| `sortBy` | `Int` | [`SortBy`](../../data/SortBy.md) |

## Response

```jsonc
{
  "data": [
    {
      "id": 1,         // Int?
      "ids": [10, 11]  // [Int]
    }
  ]
}
```

| Field | Type | Meaning |
|---|---|---|
| `data` | `List` | One item for each brand, set or category in the request |
| `data[].id` | `Int?` | ID of the brand, set or category, as sent in `ids[].id` |
| `data[].ids` | `[Int]` | Its offer IDs, in the order to show |

## Failure handling

`MercuryApi.getSectionProducts(request)` returns the response, or `null` instead of throwing on an HTTP error, a network error, a timeout or malformed JSON.

| Case | Result |
|---|---|
| The call returns `null` | No offers |
| `data` is null, missing or empty | No offers |
| An item is null, or has no `id` | The item is skipped |
| `ids` is null, missing or empty | No offers for that item |
| An offer ID is null | The ID is skipped |

Each case above is covered by a unit test.

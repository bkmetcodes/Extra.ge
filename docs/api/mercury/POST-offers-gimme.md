# POST `/offers/gimme`

Part of the [Mercury API](../MercuryApi.md).

Returns the details of the offers with the given IDs.

## Request

**Auth:** TBD

`POST https://mercury.${AppEnvironment.domain}/offers/gimme`

```jsonc
{
  "ids": [1, 2],   // [Int]
  "pageSize": 2    // Int
}
```

| Field | Type | Meaning |
|---|---|---|
| `ids` | `[Int]` | IDs of the offers, such as the ones [`/search/ids`](POST-search-ids.md) returns. TBD: `secondaryId` or another ID |
| `pageSize` | `Int` | TBD: the most offers to return |

## Response

```jsonc
{
  "data": [
    {
      "id": "…",                        // String?
      "secondaryId": 1,                 // Int?
      "referenceId": "…",               // String?
      "sellerId": "…",                  // String?
      "sellerCommercialTitle": "…",     // String?
      "sellerSlug": "…",                // String?
      "sellerSecondaryId": 1,           // Int?
      "originalPrice": 10.0,            // Double?
      "discountPrice": 8.0,             // Double?
      "discountPercent": 20.0,          // Double?
      "discountStartDate": "…",         // String?
      "discountEndDate": "…",           // String?
      "quantity": 5,                    // Int?
      "status": 1,                      // Int?: 1 or 2
      "condition": 1,                   // Int?
      "productId": "…",                 // String?
      "productSecondaryId": 1,          // Int?
      "productReferenceId": "…",        // String?
      "productTitle": "…",              // String?
      "productMainImageUrl": "https://…", // String?
      "productSlug": "…",               // String?
      "ageContentRestriction": false    // Boolean?
    }
  ],
  "hasAgeContentRestriction": false     // Boolean?
}
```

| Field | Type | Meaning |
|---|---|---|
| `data` | `List?` | The offers |
| `hasAgeContentRestriction` | `Boolean?` | TBD: whether any offer in `data` is age-restricted |

### Offer

The fields of each item in `data`:

| Field | Type | Meaning |
|---|---|---|
| `id` | `String?` | ID of the offer |
| `secondaryId` | `Int?` | Numeric ID of the offer |
| `referenceId` | `String?` | Reference ID of the offer |
| `sellerId` | `String?` | ID of the seller |
| `sellerCommercialTitle` | `String?` | Name of the seller |
| `sellerSlug` | `String?` | Slug of the seller |
| `sellerSecondaryId` | `Int?` | Numeric ID of the seller |
| `originalPrice` | `Double?` | Price before the discount |
| `discountPrice` | `Double?` | Price after the discount |
| `discountPercent` | `Double?` | Discount percent |
| `discountStartDate` | `String?` | Start date of the discount. Format TBD |
| `discountEndDate` | `String?` | End date of the discount. Format TBD |
| `quantity` | `Int?` | Quantity in stock |
| `status` | `Int?` | [`OfferStatus`](../../data/OfferStatus.md) |
| `condition` | `Int?` | TBD |
| `productId` | `String?` | ID of the product |
| `productSecondaryId` | `Int?` | Numeric ID of the product |
| `productReferenceId` | `String?` | Reference ID of the product |
| `productTitle` | `String?` | Title of the product |
| `productMainImageUrl` | `String?` | URL of the main image of the product |
| `productSlug` | `String?` | Slug of the product |
| `ageContentRestriction` | `Boolean?` | Whether the offer is age-restricted |

## Failure handling

`MercuryApi.getGimmeProducts(request)` returns the response, or `null` instead of throwing on an HTTP error, a network error, a timeout or malformed JSON.

| Case | Result |
|---|---|
| The call returns `null` | No offers |
| `data` is null, missing or empty | No offers |
| An offer is null, or has no `secondaryId`, `productSecondaryId` or `productSlug` | The offer is skipped |
| `status` is null or an unknown value | `null`: the offer is treated as in stock |
| `hasAgeContentRestriction` or `ageContentRestriction` is null | `false` |
| Any other field is null or missing | Passed on as `null` |

Each case above is covered by a unit test.

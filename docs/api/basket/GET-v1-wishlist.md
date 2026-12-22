# GET `/v1/wishlist`

Part of the [Basket API](../BasketApi.md).

Returns the products in the user's wishlist. Used by [WishlistRepository](../../data/WishlistRepository.md), only while the user is logged in.

## Request

**Auth:** [bearer token](../Networking.md#authentication)

`GET https://basket.${AppEnvironment.domain}/v1/wishlist`

| Query parameter | Value |
|---|---|
| `page` | `1` |
| `pageSize` | `2147483647`, so that every product is returned |

## Response

```jsonc
{
  "wishlistItems": [
    {
      "offerSecondaryId": 1,        // Int?
      "offerReferenceId": 1,        // Int?
      "offerStatus": 1,             // Int?: 1 or 2
      "offerPrice": 10.0,           // Double?
      "offerDiscountPrice": 8.0,    // Double?
      "offerDiscountPercent": 20.0, // Double?
      "productId": "…",             // String?
      "productSecondaryId": 1,      // Int?
      "productTitle": "…",          // String?
      "productSlug": "…",           // String?
      "productMainImage": "…",      // String?
      "sellerSecondaryId": 1,       // Int?
      "sellerCommercialTitle": "…"  // String?
    }
  ]
}
```

`offerStatus` becomes an [`OfferStatus`](../../data/OfferStatus.md).

## Failure handling

| Case | Result |
|---|---|
| HTTP error, network error, timeout or malformed JSON | The call throws, and the cached wishlist does not change |
| `wishlistItems` is null or missing | The wishlist is empty |
| An item is null, or has no `offerSecondaryId`, `productSecondaryId` or `productSlug` | The item is skipped |
| `offerStatus` is null or any other value | `null`: the product is treated as in stock |
| Any other field is null | Passed on as `null` |

Each case above is covered by a unit test.

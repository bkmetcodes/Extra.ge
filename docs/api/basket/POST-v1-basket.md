# POST `/v1/basket`

Part of the [Basket API](../BasketApi.md).

Returns the products in the user's basket and their total price. Used by [BasketRepository](../../data/BasketRepository.md), only while the user is logged in.

## Request

**Auth:** [bearer token](../Networking.md#authentication)

`POST https://basket.${AppEnvironment.domain}/v1/basket`

```jsonc
{
  "shippingZoneCode": "…", // String: the code of the user's zone
  "offerIds": [1, 2]       // [Int]?: the offerSecondaryId of each selected product. null: all products
}
```

## Response

```jsonc
{
  "items": [
    {
      "offerSecondaryId": 1,         // Int?
      "offerReferenceId": "1",       // String?
      "offerStatus": 1,              // Int?: 1 or 2
      "offerPrice": 10.0,            // Double?
      "offerDiscountPrice": 8.0,     // Double?
      "offerDiscountPercent": 20.0,  // Double?
      "productId": "…",              // String?
      "productSecondaryId": 1,       // Int?
      "productTitle": "…",           // String?
      "productSlug": "…",            // String?
      "productMainImage": "…",       // String?
      "sellerSecondaryId": 1,        // Int?
      "sellerCommercialTitle": "…",  // String?
      "quantity": 1,                 // Int?
      "originalQuantity": 5,         // Int?: the quantity in stock
      "attributes": [
        {
          "attributeName": "…",      // String?
          "value": "254",            // String?: the code of the selected value
          "valueListItems": [
            {
              "code": "254",         // String?
              "name": "XL"           // String?
            }
          ]
        }
      ]
    }
  ],
  "pricing": {
    "price": 10.0,          // Double?: before the discount
    "discountedPrice": 2.0, // Double?: the discount amount
    "totalPrice": 8.0       // Double?: what the user pays
  }
}
```

Each item field fills the [`BasketProduct`](../../data/basket/BasketStorage.md) field of the same name, except `attributes`. `offerStatus` becomes an [`OfferStatus`](../../data/OfferStatus.md).

Each attribute becomes a `BasketProductAttribute`:

| Field | From |
|---|---|
| `name` | `attributeName` |
| `value` | The `name` of the item in `valueListItems` whose `code` equals `value` |

## Failure handling

| Case | Result |
|---|---|
| HTTP error, network error, timeout or malformed JSON | The call throws, and the cached basket does not change |
| `items` is null or missing | The basket is empty |
| An item is null, or has no `offerSecondaryId`, `productSecondaryId` or `productSlug` | The item is skipped |
| `quantity` is null | `1` |
| `offerReferenceId` is not a number | `null` |
| `attributes` is null or missing | The product has no attributes |
| An attribute is null, has no name, or its `value` is not in `valueListItems` | The attribute is skipped |
| `pricing` is null or missing | `pricing` is `null` |
| Any other field is null | Passed on as `null` |

Each case above is covered by a unit test.

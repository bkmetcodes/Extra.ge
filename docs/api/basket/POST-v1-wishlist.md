# POST `/v1/wishlist`

Part of the [Basket API](../BasketApi.md).

Adds a product to the user's wishlist. Used by [WishlistRepository](../../data/WishlistRepository.md), only while the user is logged in.

## Request

**Auth:** [bearer token](../Networking.md#authentication)

`POST https://basket.${AppEnvironment.domain}/v1/wishlist`

```jsonc
{
  "offerId": 1 // Int: the product's offerSecondaryId
}
```

## Response

The response body is not read.

## Failure handling

The call throws on an HTTP error, a network error or a timeout.

# PUT `/v1/basket`

Part of the [Basket API](../BasketApi.md).

Sets the quantity of a product in the user's basket. Used by [BasketRepository](../../data/BasketRepository.md), only while the user is logged in.

## Request

**Auth:** [bearer token](../Networking.md#authentication)

`PUT https://basket.${AppEnvironment.domain}/v1/basket`

```jsonc
{
  "offerId": 1,   // Int: the product's offerSecondaryId
  "offerCount": 2 // Int: the new quantity, not the difference
}
```

## Response

The response body is not read.

## Failure handling

The call throws on an HTTP error, a network error or a timeout.

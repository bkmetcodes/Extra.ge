# DELETE `/v1/basket/offer/{offerId}`

Part of the [Basket API](../BasketApi.md).

Removes a product from the user's basket, whatever its quantity. Used by [BasketRepository](../../data/BasketRepository.md), only while the user is logged in.

## Request

**Auth:** [bearer token](../Networking.md#authentication)

`DELETE https://basket.${AppEnvironment.domain}/v1/basket/offer/{offerId}`

| Path parameter | Type | Meaning |
|---|---|---|
| `offerId` | `Int` | The product's `offerSecondaryId` |

No body.

## Response

The response body is not read.

## Failure handling

The call throws on an HTTP error, a network error or a timeout.

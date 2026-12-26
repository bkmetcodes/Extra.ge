# Basket API

**Base URL:** `https://basket.${AppEnvironment.domain}`

**Auth:** every endpoint needs the user's [bearer token](Networking.md#authentication).

The service handles both the basket and the wishlist.

## Endpoints

| Method | Path | Used by | Purpose |
|---|---|---|---|
| GET | [`/v1/wishlist`](basket/GET-v1-wishlist.md) | [WishlistRepository](../data/WishlistRepository.md) | The products in the wishlist. |
| POST | [`/v1/wishlist`](basket/POST-v1-wishlist.md) | [WishlistRepository](../data/WishlistRepository.md) | Adds a product to the wishlist |
| DELETE | [`/v1/wishlist/{offerId}`](basket/DELETE-v1-wishlist-offerId.md) | [WishlistRepository](../data/WishlistRepository.md) | Removes a product from the wishlist |
| POST | [`/v1/basket`](basket/POST-v1-basket.md) | [BasketRepository](../data/BasketRepository.md) | The products in the basket |
| PUT | [`/v1/basket`](basket/PUT-v1-basket.md) | [BasketRepository](../data/BasketRepository.md) | Updates a product in the basket |
| PUT | `/v1/basket/multiple` | TBD | Updates several products in the basket |
| DELETE | [`/v1/basket/offer/{offerId}`](basket/DELETE-v1-basket-offer-offerId.md) | [BasketRepository](../data/BasketRepository.md) | Removes a product from the basket |

> **TODO:** Document `/v1/basket/multiple`.

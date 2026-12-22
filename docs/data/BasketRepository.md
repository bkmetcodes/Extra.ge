# Basket repository

## Overview

`BasketRepository` is the single source of the user's basket for the whole app. The products are loaded from the [Basket API](../api/BasketApi.md) and cached in the local Room database. Screens always read the cached copy.

It is a Koin singleton, created when the app starts. Only a logged-in user has a basket.

## Data

| Member | Type | Meaning |
|---|---|---|
| `products` | `Flow<List<BasketProduct>?>` | The products in the basket. `null`: nothing cached and not loaded yet. Empty: loaded, and the basket has no products. |
| `productCount` | `Flow<Int>` | The number of different products in the basket, whatever their quantities, for the basket count on other screens |
| `pricing` | `StateFlow<BasketPricing?>` | The basket's prices, as calculated by the backend. Kept in memory only. `null`: not loaded yet. |

## Operations

| Function | Behaviour |
|---|---|
| `ensureLoaded()` | Loads the basket, unless it was already loaded in this session. If a load is running, waits for it. |
| `refresh()` | Always loads the basket |
| `setQuantity(offerSecondaryId, quantity)` | Sets the quantity on the backend, then loads the basket. Also adds a product that is not in the basket yet. `quantity` is at least 1: going below 1 is a `remove`. |
| `remove(offerSecondaryId)` | Removes the product on the backend, then loads the basket |
| `updatePricing(offerSecondaryIds)` | Recalculates `pricing` for the selected offers and updates those products in the cache. With no offers, `pricing` is zero and no request is sent. |

- All of them throw when a request fails, and leave the cache unchanged.
- They run one at a time.
- If a change succeeds but the load after it fails, the cache is out of date, so the next `ensureLoaded()` loads the basket again.

See [Basket API](../api/BasketApi.md) for the endpoints.

## Session

| Event | Behaviour |
|---|---|
| App start while logged in, or login | The basket is loaded for the current user zone. A failure is silent and the cached products stay. |
| User zone changed | The basket is loaded again |
| Token refresh | Nothing |
| Logout | The cached products and `pricing` are cleared |

The zone code comes from `UserZoneRepository`, which always has one. Its doc is still to be written.

## Implementation

| Doc | Contents |
|---|---|
| [Storage](basket/BasketStorage.md) | The database table and its DAO |
| [Repository](basket/BasketRepositoryImplementation.md) | The repository class and its tests |

# Wishlist repository

## Overview

`WishlistRepository` is the single source of the user's wishlist for the whole app. The wishlist is loaded from the [Basket API](../api/BasketApi.md) and cached in the local Room database. Screens always read the cached copy.

It is a Koin singleton, created when the app starts.

## Data

| Member | Type | Meaning |
|---|---|---|
| `products` | `Flow<List<WishlistProduct>?>` | The products. `null`: nothing cached and not loaded yet. Empty: loaded, and the wishlist has no products. |
| `offerIds` | `Flow<Set<Int>>` | The `offerSecondaryId` of every product, for the wishlist icons on product cards |

Both flows read from the database only while something collects them. The repository keeps no copy of the list in memory.

## Operations

| Function | Behaviour |
|---|---|
| `ensureLoaded()` | Loads the wishlist, unless it was already loaded in this session. If a load is running, waits for it. |
| `refresh()` | Always loads the wishlist |
| `add(offerSecondaryId)` | Adds the product on the backend, then loads the wishlist, because the backend does not return the added product |
| `remove(offerSecondaryId)` | Removes the product on the backend, then from the cache |

- All of them throw when a request fails, and leave the cache unchanged.
- They run one at a time, so a slow load can't bring back a product that was removed in the meantime.

## Session

| Event | Behaviour |
|---|---|
| App start while logged in, or login | The wishlist is loaded. A failure is silent and the cached products stay. |
| Token refresh | Nothing |
| Logout | The cache is cleared |

`accessTokenFlow` must not emit an empty token before the stored one has been read, because that would clear the cache.

## Loading

The whole wishlist comes in one response. See [`GET /v1/wishlist`](../api/basket/GET-v1-wishlist.md) for the request, the fields and the items that are skipped.

## Implementation

| Doc | Contents |
|---|---|
| [Storage](wishlist/WishlistStorage.md) | The database table and its DAO |
| [Repository](wishlist/WishlistRepositoryImplementation.md) | The repository class and its tests |

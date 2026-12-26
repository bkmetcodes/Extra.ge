# Wishlist repository implementation

Part of the [Wishlist repository](../WishlistRepository.md).

Reads and writes the cache through the DAO in [Wishlist storage](WishlistStorage.md).

## Repository

```kotlin
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class WishlistRepository(
    private val basketApi: BasketApi,
    private val wishlistDao: WishlistDao,
    accountPreferences: AccountPreferences,
    scope: CoroutineScope,
) {
    private val mutex = Mutex()
    private val isLoaded = MutableStateFlow(false)

    /** `null` while nothing is cached and the wishlist has not been loaded yet. */
    val products: Flow<List<WishlistProduct>?> =
        combine(wishlistDao.observeProducts(), isLoaded) { products, isLoaded ->
            products.takeIf { it.isNotEmpty() || isLoaded }
        }.distinctUntilChanged()

    val offerIds: Flow<Set<Int>> =
        wishlistDao.observeOfferIds().map { it.toSet() }.distinctUntilChanged()

    init {
        scope.launch {
            accountPreferences.accessTokenFlow
                .map { it.isNotEmpty() }
                .distinctUntilChanged()
                .collectLatest { isLoggedIn -> onSessionChanged(isLoggedIn) }
        }
    }

    /** Loads the wishlist unless it has already been loaded in this session. */
    suspend fun ensureLoaded() = mutex.withLock {
        if (!isLoaded.value) load()
    }

    suspend fun refresh() = mutex.withLock { load() }

    suspend fun add(offerSecondaryId: Int) = mutex.withLock {
        basketApi.addProductToWishlist(offerSecondaryId)
        load()
    }

    suspend fun remove(offerSecondaryId: Int) = mutex.withLock {
        basketApi.removeProductFromWishlist(offerSecondaryId)
        wishlistDao.delete(offerSecondaryId)
    }

    private suspend fun load() {
        wishlistDao.replaceAll(basketApi.getWishlist().toWishlistProducts())
        isLoaded.value = true
    }

    private suspend fun onSessionChanged(isLoggedIn: Boolean) {
        try {
            if (isLoggedIn) ensureLoaded() else clear()
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            // The cached products stay. The next ensureLoaded() or refresh() tries again.
        }
    }

    private suspend fun clear() = mutex.withLock {
        isLoaded.value = false
        wishlistDao.deleteAll()
    }
}
```

## Tests

| Case | Result |
|---|---|
| Nothing cached, not loaded | `products` is `null` |
| Loaded, no products | `products` is empty |
| Cached, load fails | `products` keeps the cached list |
| `ensureLoaded()` twice | One request |
| `add` succeeds | The wishlist is loaded again and contains the product |
| `add` fails | The cache does not change |
| `remove` fails | The product stays in the cache |
| Token refreshed | No request |
| Logout | The cache is empty and `products` is `null` |

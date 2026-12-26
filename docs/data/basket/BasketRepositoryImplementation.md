# Basket repository implementation

Part of the [Basket repository](../BasketRepository.md).

Reads and writes the cache through the DAO in [Basket storage](BasketStorage.md).

## Repository

```kotlin
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class BasketRepository(
    private val basketApi: BasketApi,
    private val basketDao: BasketDao,
    private val userZoneRepository: UserZoneRepository,
    accountPreferences: AccountPreferences,
    scope: CoroutineScope,
) {
    private val mutex = Mutex()
    private val isLoaded = MutableStateFlow(false)

    /** `null` while nothing is cached and the basket has not been loaded yet. */
    val products: Flow<List<BasketProduct>?> =
        combine(basketDao.observeProducts(), isLoaded) { products, isLoaded ->
            products.takeIf { it.isNotEmpty() || isLoaded }
        }.distinctUntilChanged()

    val productCount: Flow<Int> = basketDao.observeProductCount().distinctUntilChanged()

    private val _pricing = MutableStateFlow<BasketPricing?>(null)
    val pricing: StateFlow<BasketPricing?> = _pricing.asStateFlow()

    init {
        val isLoggedIn = accountPreferences.accessTokenFlow
            .map { it.isNotEmpty() }
            .distinctUntilChanged()

        scope.launch {
            combine(isLoggedIn, userZoneRepository.zoneCode, ::Pair)
                .distinctUntilChanged()
                .collectLatest { (isLoggedIn, _) -> onSessionChanged(isLoggedIn) }
        }
    }

    /** Loads the basket unless it has already been loaded in this session. */
    suspend fun ensureLoaded() = mutex.withLock {
        if (!isLoaded.value) load()
    }

    suspend fun refresh() = mutex.withLock { load() }

    suspend fun setQuantity(offerSecondaryId: Int, quantity: Int) = mutex.withLock {
        basketApi.updateBasket(offerSecondaryId, quantity)
        reloadAfterChange()
    }

    suspend fun remove(offerSecondaryId: Int) = mutex.withLock {
        basketApi.removeBasketProduct(offerSecondaryId)
        reloadAfterChange()
    }

    /** Recalculates [pricing] for the selected offers only. */
    suspend fun updatePricing(offerSecondaryIds: Set<Int>) = mutex.withLock {
        if (offerSecondaryIds.isEmpty()) {
            _pricing.value = BasketPricing(totalPrice = 0.0, discountedPrice = null, price = 0.0)
        } else {
            val response = getBasket(offerSecondaryIds)
            basketDao.upsert(response.toBasketProducts())
            _pricing.value = response.pricing
        }
    }

    private suspend fun load() {
        val response = getBasket(offerSecondaryIds = null)
        basketDao.replaceAll(response.toBasketProducts())
        _pricing.value = response.pricing
        isLoaded.value = true
    }

    /** If the reload fails, the cache is out of date, so the next [ensureLoaded] loads again. */
    private suspend fun reloadAfterChange() {
        try {
            load()
        } catch (e: Exception) {
            isLoaded.value = false
            throw e
        }
    }

    private suspend fun getBasket(offerSecondaryIds: Set<Int>?): BasketResponseDto =
        basketApi.getBasket(userZoneRepository.zoneCode.value, offerSecondaryIds)

    private suspend fun onSessionChanged(isLoggedIn: Boolean) {
        try {
            if (isLoggedIn) refresh() else clear()
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            // The cached products stay. The next ensureLoaded() or refresh() tries again.
        }
    }

    private suspend fun clear() = mutex.withLock {
        isLoaded.value = false
        _pricing.value = null
        basketDao.deleteAll()
    }
}
```

## Tests

| Case | Result |
|---|---|
| Logged in | One load with the current zone code |
| Zone changes | One load with the new zone code |
| Two products, with quantities 1 and 5 | `productCount` is 2 |
| `ensureLoaded()` after a load | No request |
| Token refreshed | No request |
| `updatePricing` with some offers | The other products stay in the cache |
| `updatePricing` with no offers | No request, `pricing` is zero |
| `setQuantity` or `remove` succeeds | The basket is loaded again |
| `setQuantity` fails | The cache does not change |
| `setQuantity` succeeds, the load after it fails | Throws; the next `ensureLoaded()` loads the basket |
| Attributes saved and read back | The same attributes |
| Attributes column is not valid JSON | No attributes |
| Logout | The cache is empty, `products` and `pricing` are `null` |

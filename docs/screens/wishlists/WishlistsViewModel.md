# Wishlists ViewModel

Part of the [Wishlists screen](../WishlistsScreen.md).

Uses the state, actions and events from [Wishlists screen UI state](WishlistsScreenUiState.md).

## ViewModel

The products come from [WishlistRepository](../../data/WishlistRepository.md). The basket comes from [BasketRepository](../../data/BasketRepository.md).

```kotlin
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class WishlistsViewModel(
    private val wishlistRepository: WishlistRepository,
    private val basketRepository: BasketRepository,
    private val removeProductFromWishlist: RemoveProductFromWishlistUseCase,
    private val updateBasketProduct: UpdateBasketProductUseCase,
    private val deleteBasketProduct: DeleteBasketProductUseCase,
    private val sendCartOrWishlistUpdateEvent: CartOrWishlistUpdateExtraEventUseCase,
    private val sendPageViewEvent: PageViewExtraEventUseCase,
    private val sendViewWishlistEvent: ViewWishlistExtraEventUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(WishlistsScreenUiState())
    val state: StateFlow<WishlistsScreenUiState> = _state.asStateFlow()

    private val _events = Channel<WishlistsScreenUiEvent>(Channel.BUFFERED)
    val events: Flow<WishlistsScreenUiEvent> = _events.receiveAsFlow()

    init {
        combine(
            wishlistRepository.products,
            basketRepository.products,
            ::toWishlistProductsUIData,
        )
            .onEach { products -> _state.update { it.copy(products = products) } }
            .launchIn(viewModelScope)

        loadIfNeeded()
    }

    fun onAction(action: WishlistsScreenUiAction) {
        when (action) {
            WishlistsScreenUiAction.Refresh -> refresh()
            is WishlistsScreenUiAction.IncreaseQuantity -> increaseQuantity(action.offerSecondaryId)
            is WishlistsScreenUiAction.DecreaseQuantity -> decreaseQuantity(action.offerSecondaryId)
            is WishlistsScreenUiAction.Remove -> removeFromWishlist(action.offerSecondaryId)
        }
    }

    private fun loadIfNeeded() = launchLoading {
        if (!isSuccessful { wishlistRepository.ensureLoaded() }) {
            sendEvent(WishlistsScreenUiEvent.Error)
        }
    }

    private fun refresh() {
        if (_state.value.isBusy) return
        _state.update { it.copy(isRefreshing = true) }
        viewModelScope.launch {
            try {
                if (!isSuccessful { wishlistRepository.refresh() }) {
                    sendEvent(WishlistsScreenUiEvent.Error)
                }
            } finally {
                _state.update { it.copy(isRefreshing = false) }
            }
        }
    }

    private suspend fun isSuccessful(block: suspend () -> Unit): Boolean =
        try {
            block()
            true
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            false
        }

    private fun increaseQuantity(offerSecondaryId: Int) = launchUpdate(offerSecondaryId) { product ->
        val quantity = basketQuantity(offerSecondaryId)
            ?: return@launchUpdate sendEvent(WishlistsScreenUiEvent.Error)

        when (updateBasketProduct(offerSecondaryId, quantity + 1)) {
            is ResultWrapper.Success -> {
                sendEvent(WishlistsScreenUiEvent.AddedToBasket)
                trackChange(CartOrWishlistChangeType.AddToCart, product)
            }
            is ResultWrapper.Error -> sendEvent(WishlistsScreenUiEvent.Error)
        }
    }

    private fun decreaseQuantity(offerSecondaryId: Int) = launchUpdate(offerSecondaryId) { product ->
        val quantity = basketQuantity(offerSecondaryId)
            ?: return@launchUpdate sendEvent(WishlistsScreenUiEvent.Error)
        if (quantity <= 0) return@launchUpdate

        val result = if (quantity == 1) {
            deleteBasketProduct(offerSecondaryId)
        } else {
            updateBasketProduct(offerSecondaryId, quantity - 1)
        }
        when (result) {
            is ResultWrapper.Success -> trackChange(CartOrWishlistChangeType.RemoveFromCart, product)
            is ResultWrapper.Error -> sendEvent(WishlistsScreenUiEvent.Error)
        }
    }

    private fun removeFromWishlist(offerSecondaryId: Int) = launchUpdate(offerSecondaryId) { product ->
        when (removeProductFromWishlist(offerSecondaryId)) {
            is ResultWrapper.Success ->
                trackChange(CartOrWishlistChangeType.RemoveFromWishlist, product)
            is ResultWrapper.Error -> sendEvent(WishlistsScreenUiEvent.Error)
        }
    }

    private fun launchUpdate(offerSecondaryId: Int, block: suspend (WishlistProduct) -> Unit) {
        launchLoading {
            wishlistRepository.products.first()
                ?.find { it.offerSecondaryId == offerSecondaryId }
                ?.let { product -> block(product) }
        }
    }

    /** Runs [block] with the loader shown. Ignored while another action is running. */
    private fun launchLoading(block: suspend () -> Unit) {
        if (_state.value.isBusy) return
        _state.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                block()
            } finally {
                _state.update { it.copy(isLoading = false) }
            }
        }
    }

    /** Returns `null` if the basket has not been loaded and can't be loaded now. */
    private suspend fun basketQuantity(offerSecondaryId: Int): Int? {
        if (!isSuccessful { basketRepository.ensureLoaded() }) return null
        return basketRepository.products.first().orEmpty()
            .find { it.offerSecondaryId == offerSecondaryId }
            ?.quantity ?: 0
    }

    private fun sendEvent(event: WishlistsScreenUiEvent) {
        _events.trySend(event)
    }

    fun trackScreenOpened() {
        viewModelScope.launch { sendPageViewEvent(PageTitle.WISHLIST) }
        viewModelScope.launch { sendViewWishlistEvent() }
    }

    private fun trackChange(type: CartOrWishlistChangeType, product: WishlistProduct) {
        viewModelScope.launch {
            sendCartOrWishlistUpdateEvent(
                eventName = type,
                products = listOf(
                    ExtraProductsEvents(
                        offerId = product.offerSecondaryId,
                        externalOfferId = product.offerReferenceId,
                        quantity = 1,
                        sellerCommercialTitle = product.sellerCommercialTitle,
                        originalPrice = product.offerPrice,
                        discountPrice = product.offerDiscountPrice,
                        discountPercent = product.offerDiscountPercent,
                        productId = product.productId,
                    ),
                ),
            )
        }
    }
}
```

Notes:

- An event sent while the screen is not visible waits in the channel and is handled when the screen is visible again.
- `ensureLoaded()` and `refresh()` can throw. The use cases must not: they return `ResultWrapper.Error`, and the analytics use cases ignore their own failures.
- The basket must be loaded before its quantity is changed, because the backend is sent the new total, not the difference.
- The product is read before the change starts, because after a removal it is no longer in the wishlist.

## Mapping

`toWishlistProductsUIData` merges the wishlist and the basket into the list the screen draws.

```kotlin
internal fun toWishlistProductsUIData(
    wishlist: List<WishlistProduct>?,
    basket: List<BasketProduct>?,
): List<WishlistProductUIData>? {
    if (wishlist == null) return null
    val basketByOfferId = basket.orEmpty().associateBy { it.offerSecondaryId }

    return wishlist.map { product ->
        val basketProduct = basketByOfferId[product.offerSecondaryId]
        WishlistProductUIData(
            offerSecondaryId = product.offerSecondaryId,
            productSecondaryId = product.productSecondaryId,
            productSlug = product.productSlug,
            title = product.productTitle.orEmpty(),
            imageUrl = product.productMainImage,
            sellerSecondaryId = product.sellerSecondaryId,
            sellerTitle = product.sellerCommercialTitle.orEmpty(),
            price = product.offerPrice,
            discountPrice = product.offerDiscountPrice,
            discountPercent = product.offerDiscountPercent,
            isOutOfStock = product.offerStatus == OfferStatus.OUT_OF_STOCK,
            basketQuantity = basketProduct?.quantity ?: 0,
            maxQuantity = basketProduct?.originalQuantity,
        )
    }
}
```

Notes:

- The basket is indexed by offer once, instead of being searched for every product.

## Tests

| Case | Result |
|---|---|
| Wishlist not loaded yet when the screen opens | One load, `isLoading` is `true` until it finishes |
| Already loaded when the screen opens | No load, no loader |
| First load fails, nothing cached | One `Error` event, `isLoading` is `false`, `products` is `null` |
| First load fails, products cached | One `Error` event, `isLoading` is `false`, `products` has the cached products |
| Any action while `isBusy` | Ignored |
| Increase before the basket has loaded | The basket is loaded first, then its quantity plus one is sent |
| Increase or decrease when the basket can't be loaded | One `Error` event, no change is sent |
| Increase tapped twice quickly | One request |
| Increase succeeds | One `AddedToBasket` event and one `AddToCart` analytics event |
| Increase fails, for any reason | One `Error` event, no analytics event |
| Second snackbar 2 s after the first | Stays for its own full 3 s |
| Decrease at quantity 2 | Quantity is set to 1 |
| Decrease at quantity 1 | The product is deleted from the basket |
| Decrease when not in the basket | No request |
| `Remove` | One request and one `RemoveFromWishlist` analytics event |
| Refresh fails | One `Error` event, `isRefreshing` is `false` |

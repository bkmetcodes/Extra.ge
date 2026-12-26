# Wishlists screen UI state

Part of the [Wishlists screen](../WishlistsScreen.md).

The state the screen draws, the actions it sends to the [ViewModel](WishlistsViewModel.md), and the events it receives back.

`WishlistsScreenUiState`:

| Field | Type | Meaning |
|---|---|---|
| `products` | `List<WishlistProductUIData>?` | The products. `null`: nothing cached and not loaded yet. |
| `isLoading` | `Boolean` | Whether the first load, or a basket or wishlist change, is running. Shows the loader. |
| `isRefreshing` | `Boolean` | Whether the pull-to-refresh indicator is shown |
| `isBusy` | `Boolean` | `isLoading` or `isRefreshing`: new actions are ignored |

`WishlistsScreenUiAction`:

| Action | Sent when |
|---|---|
| `Refresh` | The user pulls to refresh |
| `IncreaseQuantity` | The user taps Add or plus |
| `DecreaseQuantity` | The user taps minus |
| `Remove` | The user confirms the removal in the dialog |

`WishlistsScreenUiEvent`, sent once from the ViewModel to the screen through a `Channel`:

| Event | The screen shows |
|---|---|
| `AddedToBasket` | The `ADDED_TO_BASKET` snackbar |
| `Error` | The network error dialog |

The screen calls `trackScreenOpened()` each time it is shown, to send the page view analytics.

Opening a product or a seller is not a `WishlistsScreenUiAction`: the screen calls `onProductClick` or `onSellerClick`, and the navigation layer handles it.

```kotlin
data class WishlistsScreenUiState(
    val products: List<WishlistProductUIData>? = null,
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
) {
    val isBusy: Boolean
        get() = isLoading || isRefreshing
}

sealed interface WishlistsScreenUiAction {
    data object Refresh : WishlistsScreenUiAction
    data class IncreaseQuantity(val offerSecondaryId: Int) : WishlistsScreenUiAction
    data class DecreaseQuantity(val offerSecondaryId: Int) : WishlistsScreenUiAction
    data class Remove(val offerSecondaryId: Int) : WishlistsScreenUiAction
}

sealed interface WishlistsScreenUiEvent {
    data object AddedToBasket : WishlistsScreenUiEvent
    data object Error : WishlistsScreenUiEvent
}
```

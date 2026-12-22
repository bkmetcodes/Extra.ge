# Wishlists composables

Part of the [Wishlists screen](../WishlistsScreen.md).

## Composables

`WishlistsScreen` connects the ViewModel, handles its events, and holds the dialogs and the snackbar. `WishlistsContent` draws the state it is given and reports user actions through callbacks. It does not use the ViewModel.

```kotlin
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import beka.codes.extra.theme.White
import extra.ge.shared.generated.resources.Res
import extra.ge.shared.generated.resources.close_value
import extra.ge.shared.generated.resources.error
import extra.ge.shared.generated.resources.i_do_not_wish_to
import extra.ge.shared.generated.resources.item_deletion
import extra.ge.shared.generated.resources.item_deletion_message
import extra.ge.shared.generated.resources.network_error
import extra.ge.shared.generated.resources.yes
import kotlin.time.Duration.Companion.seconds
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

private val SnackbarDuration = 3.seconds

@Composable
fun WishlistsScreen(
    onProductClick: (WishlistProductUIData) -> Unit,
    onSellerClick: (sellerSecondaryId: Int) -> Unit,
    viewModel: WishlistsViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var snackbar by remember { mutableStateOf<ExtraSnackbarUIData?>(null) }
    var isErrorDialogVisible by rememberSaveable { mutableStateOf(false) }
    var offerIdToRemove by rememberSaveable { mutableStateOf<Int?>(null) }

    LaunchedEffect(viewModel) { viewModel.trackScreenOpened() }

    val lifecycleOwner = LocalLifecycleOwner.current
    LaunchedEffect(viewModel, lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.events.collect { event ->
                when (event) {
                    WishlistsScreenUiEvent.AddedToBasket ->
                        snackbar = ExtraSnackbarUIData(ExtraSnackbarType.ADDED_TO_BASKET)
                    WishlistsScreenUiEvent.Error -> isErrorDialogVisible = true
                }
            }
        }
    }

    LaunchedEffect(snackbar) {
        if (snackbar != null) {
            delay(SnackbarDuration)
            snackbar = null
        }
    }

    WishlistsContent(
        state = state,
        snackbar = snackbar,
        onAction = viewModel::onAction,
        onProductClick = onProductClick,
        onSellerClick = onSellerClick,
        onRemoveClick = { offerSecondaryId ->
            if (!state.isBusy) offerIdToRemove = offerSecondaryId
        },
    )

    offerIdToRemove?.let { offerSecondaryId ->
        ExtraAlertDialogUIComponent(
            title = stringResource(Res.string.item_deletion),
            message = stringResource(Res.string.item_deletion_message),
            confirmButtonText = stringResource(Res.string.yes),
            dismissButtonText = stringResource(Res.string.i_do_not_wish_to),
            onConfirm = {
                offerIdToRemove = null
                viewModel.onAction(WishlistsScreenUiAction.Remove(offerSecondaryId))
            },
            onDismiss = { offerIdToRemove = null },
        )
    }

    if (isErrorDialogVisible) {
        ExtraAlertDialogUIComponent(
            title = stringResource(Res.string.error),
            message = stringResource(Res.string.network_error),
            confirmButtonText = stringResource(Res.string.close_value),
            onConfirm = { isErrorDialogVisible = false },
            onDismiss = { isErrorDialogVisible = false },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun WishlistsContent(
    state: WishlistsScreenUiState,
    snackbar: ExtraSnackbarUIData?,
    onAction: (WishlistsScreenUiAction) -> Unit,
    onProductClick: (WishlistProductUIData) -> Unit,
    onSellerClick: (sellerSecondaryId: Int) -> Unit,
    onRemoveClick: (offerSecondaryId: Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val pullToRefreshState = rememberPullToRefreshState()

    Box(modifier.fillMaxSize()) {
        Scaffold(
            topBar = {
                Box {
                    snackbar?.let { snackbar ->
                        ExtraSnackbarUIComponent(
                            data = snackbar,
                            modifier = Modifier.align(Alignment.BottomCenter),
                        )
                    }
                    WishlistsTopAppBarUIComponent(productCount = state.products?.size)
                }
            },
            containerColor = White,
        ) { innerPadding ->
            PullToRefreshBox(
                isRefreshing = state.isRefreshing,
                onRefresh = { onAction(WishlistsScreenUiAction.Refresh) },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = innerPadding.calculateTopPadding()),
                state = pullToRefreshState,
                indicator = {
                    PullToRefreshDefaults.Indicator(
                        state = pullToRefreshState,
                        isRefreshing = state.isRefreshing,
                        modifier = Modifier.align(Alignment.TopCenter),
                        containerColor = White,
                    )
                },
            ) {
                when {
                    state.products == null -> Box(
                        Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
                    )
                    state.products.isEmpty() -> WishlistsEmptyStateUIComponent(
                        Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
                    )
                    else -> WishlistsProductList(
                        products = state.products,
                        onAction = onAction,
                        onProductClick = onProductClick,
                        onSellerClick = onSellerClick,
                        onRemoveClick = onRemoveClick,
                    )
                }
            }
        }
        LoaderUIComponent(isVisible = state.isLoading)
    }
}

@Composable
private fun WishlistsProductList(
    products: List<WishlistProductUIData>,
    onAction: (WishlistsScreenUiAction) -> Unit,
    onProductClick: (WishlistProductUIData) -> Unit,
    onSellerClick: (sellerSecondaryId: Int) -> Unit,
    onRemoveClick: (offerSecondaryId: Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 48.dp),
    ) {
        items(
            items = products,
            key = { it.offerSecondaryId },
        ) { product ->
            WishlistProductUIComponent(
                product = product,
                onClick = { onProductClick(product) },
                onSellerClick = { product.sellerSecondaryId?.let(onSellerClick) },
                onIncreaseClick = {
                    onAction(WishlistsScreenUiAction.IncreaseQuantity(product.offerSecondaryId))
                },
                onDecreaseClick = {
                    onAction(WishlistsScreenUiAction.DecreaseQuantity(product.offerSecondaryId))
                },
                onRemoveClick = { onRemoveClick(product.offerSecondaryId) },
                modifier = Modifier.animateItem(),
            )
        }
    }
}
```

Notes:

- An open dialog survives a configuration change.
- Pull to refresh wraps the product list, the empty state and the empty content area. The last two are scrollable, so that pulling works on them too.
- Items are keyed by `offerSecondaryId`, so removing a product keeps the scroll position and animates the change.
- `ExtraSnackbarUIComponent`, `ExtraAlertDialogUIComponent` and `LoaderUIComponent` are shared components. Their docs are still to be written.

## Resources

> **TODO:** Copy these from the Android app into `shared/src/commonMain/composeResources/`.

| Kind | Names |
|---|---|
| Strings | `item_deletion`, `item_deletion_message`, `yes`, `i_do_not_wish_to`, `error`, `network_error`, `close_value` |

## Tests

| Case | Result |
|---|---|
| Remove button, then dismiss | No `Remove` action is sent |

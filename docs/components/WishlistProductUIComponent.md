# Wishlist product UI component

## Overview

A single product item, composed of the product's image, prices, title and seller, a basket control and a remove button.

**Used on:** [WishlistsScreen](../screens/WishlistsScreen.md#product-list).

## Layout

From top to bottom:

1. **Product row:** the image (108 × 108 dp) and, 10 dp after it, a column with:
   - Prices
   - Title: [`medium14`](../theme/ExtraTypography.md#text-styles), `Dark`, at most 2 lines
   - Seller: [`medium12`](../theme/ExtraTypography.md#text-styles), `DarkShade70`, 1 line, hidden when blank
   - "Out of stock" label, only when the product is out of stock
2. **Actions row:** the basket control at the start, the remove button at the end
3. **Divider:** 1 dp, `DarkShade20`

The basket control depends on the product:

| Product | Basket control |
|---|---|
| Out of stock | None |
| In stock, not in the basket | Add button |
| In stock, in the basket | Counter with the current quantity |

## Behaviour

| Tap on | Result |
|---|---|
| The product | `onClick`. Does nothing when the product is out of stock. |
| The seller | `onSellerClick`. Does nothing when `sellerSecondaryId` is `null`; also works when the product is out of stock. |
| Add button, or plus in the counter | `onIncreaseClick` |
| Plus, when `canIncrease` is `false` | A tooltip above the counter with the `product_is_not_in_stock` string. `onIncreaseClick` is not called. |
| Minus in the counter | `onDecreaseClick` |
| Remove button | `onRemoveClick`. Also works when the product is out of stock. |

## Data

`WishlistProductUIData` combines a wishlist product with its quantity in the basket:

| Field | Type | From |
|---|---|---|
| `offerSecondaryId` | `Int` | Wishlist product |
| `productSecondaryId` | `Int` | Wishlist product |
| `productSlug` | `String` | Wishlist product |
| `title` | `String` | `productTitle`, empty if `null` |
| `imageUrl` | `String?` | `productMainImage` |
| `sellerSecondaryId` | `Int?` | Wishlist product |
| `sellerTitle` | `String` | `sellerCommercialTitle`, empty if `null` |
| `price` | `Double?` | `offerPrice` |
| `discountPrice` | `Double?` | `offerDiscountPrice` |
| `discountPercent` | `Double?` | `offerDiscountPercent` |
| `isOutOfStock` | `Boolean` | `offerStatus` is `OUT_OF_STOCK` |
| `basketQuantity` | `Int` | Basket product's `quantity`, `0` if it is not in the basket |
| `maxQuantity` | `Int?` | Basket product's `originalQuantity`, `null` if there is no known limit |

```kotlin
data class WishlistProductUIData(
    val offerSecondaryId: Int,
    val productSecondaryId: Int,
    val productSlug: String,
    val title: String,
    val imageUrl: String?,
    val sellerSecondaryId: Int?,
    val sellerTitle: String,
    val price: Double?,
    val discountPrice: Double?,
    val discountPercent: Double?,
    val isOutOfStock: Boolean,
    val basketQuantity: Int,
    val maxQuantity: Int?,
) {
    val canIncrease: Boolean
        get() = maxQuantity == null || basketQuantity < maxQuantity
}
```

## Resources

> **TODO:** Copy these from the Android app into `shared/src/commonMain/composeResources/`.

| Kind | Names |
|---|---|
| Strings | `add`, `out_of_stock`, `product_is_not_in_stock`, `item_deletion` |
| Drawables | `ic_basket`, `ic_bin`, `ic_warning` |

## Composable

`WishlistProductUIComponent` is stateless, apart from the tooltip's visibility.

```kotlin
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import beka.codes.extra.theme.Dark
import beka.codes.extra.theme.DarkShade20
import beka.codes.extra.theme.DarkShade70
import beka.codes.extra.theme.Purple
import beka.codes.extra.theme.Red
import beka.codes.extra.theme.RedShade5
import beka.codes.extra.theme.White
import beka.codes.extra.theme.medium12
import beka.codes.extra.theme.medium14
import beka.codes.extra.theme.semiBold12
import coil3.compose.AsyncImage
import extra.ge.shared.generated.resources.Res
import extra.ge.shared.generated.resources.add
import extra.ge.shared.generated.resources.ic_basket
import extra.ge.shared.generated.resources.ic_bin
import extra.ge.shared.generated.resources.ic_warning
import extra.ge.shared.generated.resources.item_deletion
import extra.ge.shared.generated.resources.out_of_stock
import extra.ge.shared.generated.resources.product_is_not_in_stock
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

private val ButtonShape = RoundedCornerShape(8.dp)
private val OutOfStockShape = RoundedCornerShape(12.dp)

@Composable
fun WishlistProductUIComponent(
    product: WishlistProductUIData,
    onClick: () -> Unit,
    onSellerClick: () -> Unit,
    onIncreaseClick: () -> Unit,
    onDecreaseClick: () -> Unit,
    onRemoveClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clickable(
                interactionSource = null,
                indication = null,
                enabled = !product.isOutOfStock,
                onClick = onClick,
            )
            .padding(top = 20.dp),
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            AsyncImage(
                model = product.imageUrl,
                contentDescription = null,
                modifier = Modifier.size(108.dp),
            )
            ProductInfo(product = product, onSellerClick = onSellerClick)
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp, bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            when {
                product.isOutOfStock -> Unit
                product.basketQuantity > 0 -> BasketCounter(
                    quantity = product.basketQuantity,
                    canIncrease = product.canIncrease,
                    onIncreaseClick = onIncreaseClick,
                    onDecreaseClick = onDecreaseClick,
                )
                else -> AddToBasketButton(onClick = onIncreaseClick)
            }
            Spacer(Modifier.weight(1f))
            IconButton(onClick = onRemoveClick) {
                Icon(
                    painter = painterResource(Res.drawable.ic_bin),
                    contentDescription = stringResource(Res.string.item_deletion),
                )
            }
        }
        HorizontalDivider(thickness = 1.dp, color = DarkShade20)
    }
}

@Composable
private fun ProductInfo(
    product: WishlistProductUIData,
    onSellerClick: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        ProductPricesUIComponent(
            price = product.price,
            discountPrice = product.discountPrice,
            discountPercent = product.discountPercent,
        )
        Text(
            text = product.title,
            style = medium14,
            color = Dark,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
        if (product.sellerTitle.isNotBlank()) {
            Text(
                text = product.sellerTitle,
                style = medium12,
                color = DarkShade70,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.clickable(
                    interactionSource = null,
                    indication = null,
                    enabled = product.sellerSecondaryId != null,
                    onClick = onSellerClick,
                ),
            )
        }
        if (product.isOutOfStock) OutOfStockLabel(Modifier.padding(top = 6.dp))
    }
}

@Composable
private fun OutOfStockLabel(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .background(RedShade5, OutOfStockShape)
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(Res.drawable.ic_warning),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier.size(22.dp),
        )
        Text(
            text = stringResource(Res.string.out_of_stock),
            style = medium14,
            color = Red,
        )
    }
}

@Composable
private fun AddToBasketButton(onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .clip(ButtonShape)
            .clickable(role = Role.Button, onClick = onClick)
            .border(1.dp, Purple, ButtonShape)
            .height(32.dp)
            .widthIn(min = 108.dp)
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(Res.drawable.ic_basket),
            contentDescription = null,
            tint = Purple,
        )
        Text(
            text = stringResource(Res.string.add),
            style = semiBold12,
            color = Purple,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BasketCounter(
    quantity: Int,
    canIncrease: Boolean,
    onIncreaseClick: () -> Unit,
    onDecreaseClick: () -> Unit,
) {
    val tooltipState = rememberTooltipState()
    val scope = rememberCoroutineScope()

    TooltipBox(
        positionProvider = TooltipDefaults.rememberTooltipPositionProvider(TooltipAnchorPosition.Above),
        tooltip = {
            PlainTooltip(
                shape = ButtonShape,
                containerColor = Dark,
                contentColor = White,
            ) {
                Text(
                    text = stringResource(Res.string.product_is_not_in_stock),
                    style = medium14,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                )
            }
        },
        state = tooltipState,
        enableUserInput = false,
    ) {
        BasketCounterUIComponent(
            quantity = quantity,
            onDecreaseClick = onDecreaseClick,
            onIncreaseClick = {
                if (canIncrease) onIncreaseClick() else scope.launch { tooltipState.show() }
            },
        )
    }
}
```

Notes:

- The product's basket quantity is part of its own data, so a basket change redraws only the affected product.
- `modifier` is applied only to the outer `Column`.
- The image is loaded with Coil 3. It has no content description, because the title next to it names the product.
- `ProductPricesUIComponent` and `BasketCounterUIComponent` are shared components. Their docs are still to be written.

## Tests

| Product | Result |
|---|---|
| In stock, `basketQuantity = 0` | Add button |
| In stock, `basketQuantity = 2`, `maxQuantity = 5` | Counter; plus calls `onIncreaseClick` |
| In stock, `basketQuantity = 5`, `maxQuantity = 5` | Counter; plus shows the tooltip only |
| In stock, `basketQuantity = 5`, `maxQuantity = null` | Counter; plus calls `onIncreaseClick` |
| Out of stock, any quantity | "Out of stock" label, no basket control, product not tappable |
| `sellerTitle` blank | No seller line |
| `sellerSecondaryId = null` | Seller shown but not tappable |

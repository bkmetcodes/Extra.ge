# Wishlists empty state UI component

## Overview

A message telling the user that their wishlist has no products yet, made up of an icon, a text and a subtext.

It is display-only: it has no buttons and is not tappable.

**Used on:** [WishlistsScreen](../screens/WishlistsScreen.md#empty-state), in place of the product list.

## Layout

| Part | Resource |
|---|---|
| Icon | `ic_empty_wishlist_result` drawable |
| Text | `your_wishlists_is_empty` string |
| Subtext | `add_everything_that_you_can_find_on_extra` string |

> **TODO:** Copy these resources from the Android app into `shared/src/commonMain/composeResources/`.

## Composable

`WishlistsEmptyStateUIComponent` is stateless. Its size is set by the caller through `modifier`.

```kotlin
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import extra.ge.shared.generated.resources.Res
import extra.ge.shared.generated.resources.add_everything_that_you_can_find_on_extra
import extra.ge.shared.generated.resources.ic_empty_wishlist_result
import extra.ge.shared.generated.resources.your_wishlists_is_empty
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun WishlistsEmptyStateUIComponent(modifier: Modifier = Modifier) {
    EmptyStateUIComponent(
        icon = painterResource(Res.drawable.ic_empty_wishlist_result),
        text = stringResource(Res.string.your_wishlists_is_empty),
        subtext = stringResource(Res.string.add_everything_that_you_can_find_on_extra),
        modifier = modifier,
    )
}
```

Notes:

- `EmptyStateUIComponent` is a shared component that arranges and styles the three parts. Its doc is still to be written.

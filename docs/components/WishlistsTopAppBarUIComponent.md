# Wishlists top app bar UI component

## Overview

A white bar under the status bar with a single row of text, aligned to the start: the screen title followed by the number of products.

The bar is fixed: it is not part of the scrollable content. It has no navigation icon and no actions.

**Used on:** [WishlistsScreen](../screens/WishlistsScreen.md#top-app-bar), at the top of the screen.

## Layout

| Part | Text | Style | Colour |
|---|---|---|---|
| Title | `wishlist` string | [`bold18`](../theme/ExtraTypography.md#text-styles) | `Dark` |
| Product count | `product_count` plural string | [`medium12`](../theme/ExtraTypography.md#text-styles) | `DarkShade60` |

- The count sits 12 dp after the title. Both texts share one baseline.
- The count is hidden while it is unknown (`null`) or negative. `0` is shown ("0 პროდუქტი").
- Both texts stay on one line. If space runs out, the title is shortened with an ellipsis and the count is always shown in full.
- The bar's white background also fills the area behind the status bar. The bar's content starts below it.
- Screen readers read the row as one heading, for example "რჩეულები, 5 პროდუქტი".

## Strings

In `shared/src/commonMain/composeResources/values/strings.xml`:

| Name | Kind | Value |
|---|---|---|
| `wishlist` | `string` | `რჩეულები` |
| `product_count` | `plurals` | `one` and `other`: `%d პროდუქტი` |

## Composable

`WishlistsTopAppBarUIComponent` is stateless. It takes the count as a plain `Int?`, not the whole screen state, so it recomposes only when the count changes.

```kotlin
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import beka.codes.extra.theme.Dark
import beka.codes.extra.theme.DarkShade60
import beka.codes.extra.theme.White
import beka.codes.extra.theme.bold18
import beka.codes.extra.theme.medium12
import extra.ge.shared.generated.resources.Res
import extra.ge.shared.generated.resources.product_count
import extra.ge.shared.generated.resources.wishlist
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WishlistsTopAppBarUIComponent(
    productCount: Int?,
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        title = {
            Row(
                modifier = Modifier.semantics(mergeDescendants = true) { heading() },
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = stringResource(Res.string.wishlist),
                    style = bold18,
                    color = Dark,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .alignByBaseline()
                        .weight(1f, fill = false),
                )
                if (productCount != null && productCount >= 0) {
                    Text(
                        text = pluralStringResource(
                            Res.plurals.product_count,
                            productCount,
                            productCount,
                        ),
                        style = medium12,
                        color = DarkShade60,
                        maxLines = 1,
                        modifier = Modifier.alignByBaseline(),
                    )
                }
            }
        },
        modifier = modifier,
        colors = TopAppBarDefaults.topAppBarColors(containerColor = White),
    )
}
```

Notes:

- Status bar padding comes from `TopAppBar`'s default `windowInsets`. The bar adds no padding or background of its own for the status bar.
- No `scrollBehavior` is passed, so the bar never collapses or changes colour.
- `modifier` is applied only to `TopAppBar`. Inner elements start from a fresh `Modifier`.
- `alignByBaseline()` lines up the two texts on their baselines, whatever their font sizes.
- `weight(1f, fill = false)` lets the title shrink when space is short, without pushing the count out of the row.

## Tests

| `productCount` | Result |
|---|---|
| `null` | Title only |
| `-1` | Title only |
| `0` | Title and "0 პროდუქტი" |
| `5` | Title and "5 პროდუქტი" |
| Any, with a very long title | Title ends in an ellipsis, count shown in full |

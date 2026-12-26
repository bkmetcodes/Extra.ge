# Wishlists screen

## Overview

Wishlists is the fourth tab of the bottom navigation bar. It is the start entry of [WishlistsNavDisplay](../navigation/WishlistsNavDisplay.md).

## Entry points

- Selecting the Wishlists tab in the bottom navigation bar while logged in. A user who is not logged in is taken to Authorization instead, so this screen has no guest state.

## Layout

From top to bottom:

1. **Top app bar** (fixed)
2. **Content** (scrollable list of wishlists or empty state)

A snackbar, a loader or a dialog can appear over the screen.

## Components

### Top app bar

Fixed at the top of the screen: the content scrolls under it and the bar does not move. It shows the screen title and the number of products in the content. See the [Wishlists top app bar](../components/WishlistsTopAppBarUIComponent.md) component doc.

### Product list

Shown when the wishlist has at least one product. It is a vertical list that fills the content area, with each product drawn by a [WishlistProductUIComponent](../components/WishlistProductUIComponent.md).

### Empty state

Shown when the wishlist has loaded and has no products. It fills the content area. See the [Wishlists empty state](../components/WishlistsEmptyStateUIComponent.md) component doc.

### Loader

`LoaderUIComponent`, drawn over the whole screen while `isLoading` is `true`. It blocks taps on everything below it.

## States

| State | Shown |
|---|---|
| Cached products, first load running | [Loader](#loader) over the cached products. They are replaced when the load finishes. |
| Cached products, first load failed | The network error dialog over the cached products, which stay on screen |
| Nothing cached, first load running | [Loader](#loader) over the whole screen. No product count and no empty state. |
| Nothing cached, first load failed | The network error dialog over an empty content area. Pulling to refresh tries again. |
| Refreshing | The pull-to-refresh indicator. The current content stays on screen. |
| Changing the basket or the wishlist | [Loader](#loader) over the whole screen. Other actions are blocked. |
| Added to the basket | The `ADDED_TO_BASKET` snackbar |
| Plus tapped at the maximum quantity | A tooltip on the [basket counter](../components/WishlistProductUIComponent.md#behaviour) |
| Any failed change, or a failed refresh | The network error dialog. The content does not change. |

The snackbar slides out from behind the top app bar and is hidden after 3 seconds. A new snackbar replaces the current one and restarts the 3 seconds.

## User actions

### Refresh

Pulling down at the top of the content reloads the wishlist. Pulling during a refresh, or while the loader is shown, does nothing.

### View product details

Tapping an in-stock product opens [ProductDetailsScreen](ProductDetailsScreen.md) for it.

### View the seller

Tapping the seller's name opens [SellerResultScreen](SellerResultScreen.md) for that seller.

### Change the quantity in the basket

- The Add button puts one item in the basket. Plus and minus change the quantity by one.
- Minus at quantity 1 removes the product from the basket.
- Plus at the maximum quantity shows a tooltip on the basket counter and sends no request.

### Remove a product from the wishlist

The remove button opens a confirmation dialog. The product is removed only after the user confirms.

### Go back

The system back action opens the Home tab.

### One action at a time

The first load, a refresh, and every basket or wishlist change block each other. While one is running (`isBusy`), the others are ignored, not queued.

## Analytics

| Event | Sent when |
|---|---|
| Page view (`PageTitle.WISHLIST`) and view wishlist | The screen is shown |
| `AddToCart` | The quantity was increased |
| `RemoveFromCart` | The quantity was decreased |
| `RemoveFromWishlist` | The product was removed from the wishlist |

The last three are sent only after the change succeeds, always with quantity 1.

> **TODO:** Document the analytics events: the endpoint they are sent to and the data each one contains.

## Implementation

| Doc | Contents |
|---|---|
| [UI state](wishlists/WishlistsScreenUiState.md) | The state, actions and events |
| [ViewModel](wishlists/WishlistsViewModel.md) | The ViewModel, the mapping to UI data, and the tests |
| [Composables](wishlists/WishlistsComposables.md) | The screen's composables and resources |

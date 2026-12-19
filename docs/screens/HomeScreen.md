# Home screen

**Status:** Draft

## Overview

Home is the first tab of the bottom navigation bar and the screen the app opens on. It is a single vertically scrollable page with a header on top. Below the header is a feed whose content and order are mostly decided by the backend.

## Entry points

- Opening the app.
- Selecting the Home tab in the bottom navigation bar.

## Layout

From top to bottom:

1. **Header**
   - Delivery Address Selector
   - Search field
2. **Content** (scrollable)
   1. Ribbon, if the backend returns one
   2. Hero Banners
   3. Dynamic sections, in the order the backend returns them (see [Dynamic sections](#dynamic-sections))
   4. Standard section: recently viewed products

### Header scroll behaviour

The header holds two components: the Delivery Address Selector and the Search field.

- When the user scrolls down, the Delivery Address Selector scrolls up out of view and is hidden. The Search field stays visible.
- When the user scrolls back up, the Delivery Address Selector comes back into view.

## Components

### Ribbon

The first item of the content, shown only when the backend returns it. If it is not shown, the rest of Home loads as normal. See the [Ribbon](../components/RibbonUIComponent.md) component doc for its data and composable, and the [endpoint doc](../api/marketing/GET-api-banners-ribbon.md#failure-handling) for failure handling.

### Hero Banners

The second item of the content. Tapping a banner opens its target (see [Click a banner](#click-a-banner)).

### Dynamic sections

After Hero Banners comes a list of sections built from the backend response. Each section has one of these types:

| Type | Description |
|---|---|
| Miniboxes | TBD |
| MiniBanners | TBD |
| FourProductBoxes | TBD |
| Wide Section | TBD |
| MiniSection | TBD |
| FourProductBox-type2 | TBD |

### Standard section: recently viewed products

The last section of the page. It shows the products the user has recently viewed. The list comes from the backend.

## States

### Loading

When Home opens, all of its requests start at the same time. Each section appears when its own request finishes, so one slow or failed request doesn't hold up the others.

- **Ribbon:** no skeleton. Nothing is drawn until its request returns a Ribbon. Then it appears at the top of the content and pushes the rest down.
- **Other sections:** each shows a skeleton while it loads. Skeletons are described in each section's doc.

### Pull to refresh

Pulling down at the top of the content refreshes Home:

- Every request that builds Home runs again.
- The refresh indicator shows until all of them have finished.
- The current content stays on screen while refreshing, and skeletons are not shown again. Each section is replaced when its own request finishes.
- If the new Ribbon request returns no Ribbon (none configured, or the request failed), the Ribbon is removed.
- Pulling again while the first load or a refresh is still running does nothing.

## User actions

### Refresh

Pulling down at the top of the content reloads Home (see [Pull to refresh](#pull-to-refresh)).

### Add or remove a product from the Wishlist

The user can add a product to the Wishlist, or remove it, directly from a product card on Home.

### View product details

Tapping a product opens Product Details for that product.

### Click a banner

Tapping a banner opens the banner's target.

### Change the delivery address

Tapping the Delivery Address Selector lets the user change their delivery address.

### Search

The user enters a query in the Search field and is taken to the Result screen for that query.

## API calls

| Endpoint | Service | Builds |
|---|---|---|
| [`GET /api/banners/ribbon`](../api/marketing/GET-api-banners-ribbon.md) | [Marketing](../api/MarketingApi.md) | [Ribbon](../components/RibbonUIComponent.md) |

TBD: the endpoints that return the other Home sections, the recently viewed products and the delivery address, and the wishlist add and remove calls.

## State

`HomeState` (see [MVI](../../CLAUDE.md#presentation)):

| Field | Type | Meaning |
|---|---|---|
| `ribbon` | `RibbonUIData?` | The Ribbon. `null`: no Ribbon is shown. |
| `isRefreshing` | `Boolean` | Whether the pull-to-refresh indicator is shown |

`HomeIntent`:

| Intent | Sent when |
|---|---|
| `Refresh` | The user pulls to refresh |

Each section's doc adds its own fields.

## Open questions

- **Header layout:** are the Delivery Address Selector and the Search field side by side or stacked? If stacked, which one is on top?
- **Header reveal:** does the Delivery Address Selector come back as soon as the user scrolls up, or only when they reach the top of the page?
- **Search field:** does the user type directly on Home, or does tapping the field open a separate search screen (with history or suggestions) first?
- **Hero Banners:** are they always present, or can the backend leave them out? Is it a carousel, and does it auto-scroll?
- **Dynamic sections:** what does each type look like, which components does it contain, and does it have a header that links to a catalog page?
- **Banner targets:** what can a banner open (catalog, product, seller, external link…)? How is the target encoded in the response?
- **Delivery address:** what does changing the address open (a bottom sheet, a screen, a map)? What is shown to a guest or a user with no saved address? Does the address change the Home content?
- **Wishlist for guests:** what happens when a guest taps the wishlist button?
- **Recently viewed:** is the section hidden when the list is empty? Is it shown to guests?
- **Errors:** what is shown when a section's request fails? Is there a full-screen error (for example when there is no internet)?
- **Single or multiple requests:** is the whole page built from one response, or do some sections load separately?

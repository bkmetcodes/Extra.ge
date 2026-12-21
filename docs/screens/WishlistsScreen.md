# Wishlists screen

**Status:** Draft

## Overview

Wishlists is the fourth tab of the bottom navigation bar. It is the start entry of [WishlistsNavDisplay](../navigation/WishlistsNavDisplay.md).

## Entry points

- Selecting the Wishlists tab in the bottom navigation bar.

## Layout

From top to bottom:

1. **Top app bar** (fixed)
2. **Content** (scrollable): TBD

## Components

### Top app bar

Fixed at the top of the screen: the content scrolls under it and the bar does not move. It shows the screen title and the number of products in the content. See the [Wishlists top app bar](../components/WishlistsTopAppBarUIComponent.md) component doc.

The count is `null`, and hidden, until the content has loaded.

## Open questions

- **Guests:** what does the screen show to a user who is not logged in?

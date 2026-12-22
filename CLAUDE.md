# CLAUDE.md

## Project

This is the Extra.ge mobile app for Android and iOS, written in Kotlin Multiplatform. Both platforms share one UI, built with Compose Multiplatform.

### Presentation

The presentation layer is built on the Model-View-Intent (MVI) architecture.

| Topic | Doc |
|---|---|
| Navigation | [docs/presentation/Navigation.md](docs/presentation/Navigation.md) |
| Typography | [docs/theme/ExtraTypography.md](docs/theme/ExtraTypography.md) |

### Data

| Topic | Doc |
|---|---|
| Networking | [docs/api/Networking.md](docs/api/Networking.md) |
| Back-end | [docs/api/Backend.md](docs/api/Backend.md) |
| Wishlist repository | [docs/data/WishlistRepository.md](docs/data/WishlistRepository.md) |
| Basket repository | [docs/data/BasketRepository.md](docs/data/BasketRepository.md) |

### Setup

| Topic | Doc |
|---|---|
| Dependency injection | [docs/architecture/Koin.md](docs/architecture/Koin.md) |
| Environments | [docs/architecture/Environments.md](docs/architecture/Environments.md) |

## TODO

- Configure environments. `Environments.md` describes the planned setup, but it is not configured in the build yet.
- Set up Ktor and OkHttp. See [Networking](docs/api/Networking.md).
- Set up Koin. See [Dependency injection](docs/architecture/Koin.md).
- Set up minification and shrinking on both platforms.
- Document `LoaderUIComponent`. It must block taps on everything below it. See [Wishlists screen](docs/screens/WishlistsScreen.md#loader).
- Document `ExtraSnackbarUIComponent`. It slides out from behind the top app bar. See [Wishlists screen](docs/screens/WishlistsScreen.md#states).
- Document `ExtraAlertDialogUIComponent`, including a shared version for the network error. See [Wishlists screen](docs/screens/WishlistsScreen.md#states).
- Document the shared `EmptyStateUIComponent`. It must centre its content inside a scrollable area. See [Wishlists empty state](docs/components/WishlistsEmptyStateUIComponent.md).
- Document `ProductPricesUIComponent`. It shows the price, the discounted price and the discount percent. See [Wishlist product](docs/components/WishlistProductUIComponent.md).
- Document `BasketCounterUIComponent`. It shows the quantity with minus and plus buttons. See [Wishlist product](docs/components/WishlistProductUIComponent.md).

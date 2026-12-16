# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

Kotlin Multiplatform + Compose Multiplatform app ("Extra.ge"; Gradle root project `Extra.ge`) targeting Android and iOS. The UI is written once in Compose across the `core/` and `feature/` modules, wired together in `shared/` and hosted by thin platform shells. The app skeleton is in place (navigation, DI, MVI, persistence and networking plumbing); feature screens are placeholders until their endpoints are documented.

This is a KMP rewrite of the official Extra.ge Android app, built by Extra.ge's own Android developer. Extra.ge (https://extra.ge) is a large Georgian e-commerce marketplace. Its own products sit alongside third-party sellers ("extra market"). The website's mobile layout is the main UX reference.

## Existing Android app (being ported)

- REST backend made of several microservices. Endpoints are documented below as they get added; don't guess endpoints.
- Old stack: MVI, Hilt, Retrofit/OkHttp, Room, DataStore, Coil, Navigation 2, separate Activities for Auth and Checkout.
- KMP stack (decided): MVI, **Koin** (for Hilt), **Ktor** with the OkHttp engine on Android and Darwin on iOS (for Retrofit), **Room KMP**, **DataStore KMP**, **Coil 3**, **Navigation 3** (JetBrains KMP artifact), kotlinx-serialization. Auth and Checkout are full-screen flows on the root back stack, not Activities.
- Each microservice has its own base URL. `core/network/.../ExtraService.kt` lists them; the entries and URLs are placeholders until documented.
- Login is required for Wishlist and Basket (a guest prompt opens the Auth flow). Home, Categories and Profile are open to guests.
- Moitane (bottom bar item) opens the Moitane app if installed, else its store page. Its identifiers are TODO placeholders in `ExternalApp.Moitane`, the `<queries>` entry in `androidApp/src/main/AndroidManifest.xml` and `LSApplicationQueriesSchemes` in `iosApp/iosApp/Info.plist`.

## Product reference (from extra.ge mobile web)

- **UI language:** Georgian. Prices are in GEL (`₾`), shown as the current price, an optional crossed-out old price and a red discount badge (`-28%`).
- **Bottom navigation (6 tabs):** Home, Categories, a third tab (list-style icon), Wishlist, Cart, Profile.
- **Top bar:** logo, a rounded search field (placeholder "მოძებნე რაც გაგიხარდება"), and a chat icon. Under it is a delivery address selector ("სად გსურს შენი ამანათის მიღება").
- **Home feed:** a promo banner carousel, then many horizontal product rows grouped by category (bags, perfume, fridges…) or by brand (DJI, Dyson, LG, Bosch…). Each row has a header that links to a catalog page. Promo tiles appear in between.
- **Other sections and URL paths:** `catalog/{slug}/{id}`, `product/{slug}/{productId}/{variantId}`, `seller/{slug}/{id}`, `brands`, `sellers`, `discount`, `wishlist`, `basket`, `become-seller`, pickup points (`static/gatanis-tsertili`).
- **Styling:** purple brand color (about `#6B2CF5`), white background, rounded cards with light grey borders.

## Commands

- Build Android debug APK: `./gradlew :androidApp:assembleDebug`
- Install on a connected device/emulator: `./gradlew :androidApp:installDebug`
- All tests on the JVM/Android host (fastest): `./gradlew testAndroidHostTest`
- All tests on the iOS simulator: `./gradlew iosSimulatorArm64Test`
- One module / one test: `./gradlew :core:navigation:testAndroidHostTest --tests "beka.codes.extra.core.navigation.TabNavigationStateTest"`
- Check the iOS framework links: `./gradlew :shared:linkDebugFrameworkIosSimulatorArm64`
- `KoinModulesTest` (in `shared/src/androidHostTest`) runs Koin's `verify()` over every module. When a ViewModel takes a new Koin parameter or a definition is built by a factory function, add the type to its `extraTypes`.
- iOS app: open `iosApp/iosApp.xcodeproj` in Xcode and run. The Xcode build phase calls `./gradlew :shared:embedAndSignAppleFrameworkForXcode`, so the Kotlin framework is rebuilt as part of the Xcode build.

There is no lint/format tooling configured.

## Architecture

### Modules
Every module is a KMP library (android + iosArm64 + iosSimulatorArm64) built with the AGP `com.android.kotlin.multiplatform.library` plugin. Shared Gradle setup lives in convention plugins in `build-logic/convention`:
- `extra.kmp.library`: targets, namespace (`:feature:home` → `beka.codes.extra.feature.home`), coroutines and test deps.
- `extra.kmp.compose`: adds Compose Multiplatform. The Compose resources class is `<namespace>.resources.Res`.
- `extra.kmp.feature`: Compose plus every dependency a feature may use (core modules, Koin, lifecycle, Navigation 3).
- `extra.room`: KSP + Room compiler for each target, with schemas exported to `<module>/schemas` (commit them).

| Module | Contents |
|---|---|
| `core:common` | `DataResult<T, E>`, `DataError`, `DispatcherProvider`, `AppConfig` |
| `core:domain` | Domain interfaces and use cases shared by features (`SessionRepository`, `ExternalAppLauncher`) |
| `core:mvi` | `MviViewModel<State, Intent, Effect>`, `CollectEffect` |
| `core:network` | `HttpClientFactory`, `ExtraService`, `safeCall {}` → `DataResult`; one Koin `HttpClient` per service: `get(named(ExtraService.X))` |
| `core:database` | Room `ExtraDatabase` (placeholder `search_history` table) |
| `core:datastore` | DataStore-backed `SessionRepository` (tokens) |
| `core:designsystem` | `ExtraTheme`, `PriceText`, `PlaceholderScreen`, `GuestPrompt`, Coil setup, **all shared Georgian strings** (public `Res`) |
| `core:navigation` | Every `NavKey` (`Routes.kt`), `Tab`, `Navigator`, `TabNavigationState`, `BottomSheetSceneStrategy` |
| `feature:*` | home, categories, wishlist, basket, profile; shared destinations product, merchant, result; flows auth, checkout |
| `shared` | Umbrella: `App()`, root and tab navigation, `initKoin`, platform services. The only iOS framework (`Shared`) |

Rules: features depend on `core:*` only, never on each other, and navigate by pushing routes from `core:navigation`. Only `shared` knows every feature. Inside a feature, use `data/` (DTOs, data sources, repository impl), `domain/` (models, repository interfaces, use cases) and `presentation/`, adding the packages as they get content.

### Feature pattern (MVI)
Per screen: `XContract.kt` (`XState : UiState`, `XIntent : UiIntent`, `XEffect : UiEffect`), `XViewModel : MviViewModel`, and `XScreen.kt` with a stateful `XRoot(navigator, viewModel = koinViewModel())`. `XRoot` collects effects with `CollectEffect` and calls a stateless `XScreen(state, onIntent)`. Navigation is an effect (`Navigate(route)`) handled in `XRoot`. A ViewModel that needs its route gets it as a Koin parameter: `koinViewModel { parametersOf(route) }`. Each feature also has `navigation/XEntries.kt` (`fun EntryProviderScope<NavKey>.xEntries(navigator)`) and `di/XModule.kt`; register both in `shared` (`MainTabs.kt`, `di/InitKoin.kt`).

### Navigation (Navigation 3)
- Root back stack (`shared/.../navigation/AppNavHost.kt`): `[MainTabsRoute]`. `RootRoute`s (`AuthFlowRoute`, `CheckoutFlowRoute`) are pushed above it, cover the bottom bar, and pop themselves through their `onFinished(result)` callback.
- `MainTabs.kt`: one back stack per `Tab`, held in `TabNavigationState`. All tabs' entries are decorated on every composition so state and ViewModels survive tab switches. Content keys are `tab:index:key`, so they stay unique even when one route is in a stack twice. `TabNavigationState.navigate` ignores a push equal to the current top (double taps). The Home stack is shown underneath the current tab, so back from another tab's root goes to Home. Reselecting a tab pops it to its root.
- Shared destinations (`ProductDetailsRoute`, `MerchantRoute`, `ResultRoute`) are registered in every tab, so they open inside the active tab. `AppNavigator` sends `RootRoute`s to the root stack and everything else to the current tab.
- Flows have their own inner `NavDisplay`. Checkout's ViewModel is scoped to the whole flow and shared by its screens and bottom sheets. A bottom sheet is an entry with `metadata = BottomSheetSceneStrategy.bottomSheet()`.
- New routes go in `core/navigation/.../Routes.kt` under the sealed `Route`, which registers them for iOS state saving automatically.

### Platform shells
- **`androidApp/`**: `ExtraApplication` calls `initKoin(AppConfig(isDebug), androidContext(...))`. `MainActivity` calls `setContent { App() }`.
- **`iosApp/`**: `ContentView.swift` embeds `MainViewControllerKt.MainViewController()`, which starts Koin once and wraps `App()`. Put SwiftUI-only code here.
- Platform code uses `expect`/`actual` or platform Koin modules (`databaseBuilderModule`, `dataStorePlatformModule`, `sharedPlatformModule`).

Dependency and SDK versions are centralized in `gradle/libs.versions.toml` (Kotlin 2.5, AGP 9.3, Compose Multiplatform 1.13, Koin 4.2, Ktor 3.6, Room 2.8, Navigation 3 1.2, compile/target SDK 37, min SDK 26, JVM target 11). Add new dependencies there and reference them via `libs.*`.

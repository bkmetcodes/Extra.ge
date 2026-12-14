# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

Kotlin Multiplatform + Compose Multiplatform app ("Extra.ge"; Gradle root project `Extra.ge`) targeting Android and iOS. The UI is written once in Compose in `shared/` and hosted by thin platform shells. It is currently close to the KMP wizard template.

This is a KMP rewrite of the official Extra.ge Android app, built by Extra.ge's own Android developer. Extra.ge (https://extra.ge) is a large Georgian e-commerce marketplace. Its own products sit alongside third-party sellers ("extra market"). The website's mobile layout is the main UX reference.

## Existing Android app (being ported)

- REST backend made of several microservices. Endpoints are documented below as they get added; don't guess endpoints.
- Stack: MVI, Hilt, Retrofit, Coil, Navigation 2. The KMP version should keep MVI and move to Navigation 3. Hilt and Retrofit are Android-only, so their multiplatform replacements are still to be chosen.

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
- Shared tests on the JVM/Android host (fastest): `./gradlew :shared:testAndroidHostTest`
- Shared tests on the iOS simulator: `./gradlew :shared:iosSimulatorArm64Test`
- Run a single test: `./gradlew :shared:testAndroidHostTest --tests "beka.codes.extra.SharedCommonTest.example"`
- iOS app: open `iosApp/iosApp.xcodeproj` in Xcode and run. The Xcode build phase calls `./gradlew :shared:embedAndSignAppleFrameworkForXcode`, so the Kotlin framework is rebuilt as part of the Xcode build.

There is no lint/format tooling configured.

## Architecture

- **`shared/`**: the KMP library module, built with the AGP `com.android.kotlin.multiplatform.library` plugin (the `kotlin { android { ... } }` block, not a classic `android {}` block). It produces a static iOS framework named `Shared` for `iosArm64` and `iosSimulatorArm64`.
  - `commonMain`: all UI (`App()` composable) and business logic. Platform-specific behavior goes through `expect`/`actual` (see `Platform.kt` with `Platform.android.kt` / `Platform.ios.kt`).
  - `iosMain/MainViewController.kt`: exposes `MainViewController()`, which wraps `App()` in a `ComposeUIViewController`.
  - Tests: `commonTest` (shared, runs on every target), `androidHostTest` (JVM host tests, Android resources included), `iosTest`. An `androidDeviceTest` source set is set up for instrumented tests.
  - Compose resources live in `shared/src/commonMain/composeResources/`. The generated accessor is `extra.ge.shared.generated.resources.Res` (derived from the project name), not the `beka.codes.extra` package.
- **`androidApp/`**: Android application module (`applicationId` `beka.codes.extra`). `MainActivity` just calls `setContent { App() }`.
- **`iosApp/`**: Xcode project. `ContentView.swift` embeds `MainViewControllerKt.MainViewController()` via `UIViewControllerRepresentable`. Put SwiftUI-only code here.

Dependency and SDK versions are centralized in `gradle/libs.versions.toml` (Kotlin 2.5, AGP 9.3, Compose Multiplatform 1.13, compile/target SDK 37, min SDK 26, JVM target 11). Add new dependencies there and reference them via `libs.*`.

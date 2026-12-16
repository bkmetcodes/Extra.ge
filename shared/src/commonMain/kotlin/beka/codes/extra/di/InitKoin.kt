package beka.codes.extra.di

import beka.codes.extra.core.common.AppConfig
import beka.codes.extra.core.common.DefaultDispatcherProvider
import beka.codes.extra.core.common.DispatcherProvider
import beka.codes.extra.core.database.di.databaseModule
import beka.codes.extra.core.datastore.di.dataStoreModule
import beka.codes.extra.core.domain.di.domainModule
import beka.codes.extra.core.network.di.networkModule
import beka.codes.extra.feature.auth.di.authModule
import beka.codes.extra.feature.basket.di.basketModule
import beka.codes.extra.feature.categories.di.categoriesModule
import beka.codes.extra.feature.checkout.di.checkoutModule
import beka.codes.extra.feature.home.di.homeModule
import beka.codes.extra.feature.merchant.di.merchantModule
import beka.codes.extra.feature.product.di.productModule
import beka.codes.extra.feature.profile.di.profileModule
import beka.codes.extra.feature.result.di.resultModule
import beka.codes.extra.feature.wishlist.di.wishlistModule
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

/** Platform services implemented in `:shared` itself (e.g. the external app launcher). */
internal expect val sharedPlatformModule: Module

internal val coreModules: List<Module> = listOf(domainModule, networkModule, databaseModule, dataStoreModule)

internal val featureModules: List<Module> = listOf(
    homeModule,
    categoriesModule,
    wishlistModule,
    basketModule,
    profileModule,
    productModule,
    merchantModule,
    resultModule,
    authModule,
    checkoutModule,
)

internal fun appModule(appConfig: AppConfig): Module = module {
    single { appConfig }
    single<DispatcherProvider> { DefaultDispatcherProvider }
}

/**
 * Starts Koin. Called once by each platform shell before `App()`:
 * Android from `ExtraApplication`, iOS from `MainViewController`.
 */
fun initKoin(appConfig: AppConfig, platformDeclaration: KoinAppDeclaration = {}) {
    startKoin {
        platformDeclaration()
        modules(listOf(appModule(appConfig), sharedPlatformModule) + coreModules + featureModules)
    }
}

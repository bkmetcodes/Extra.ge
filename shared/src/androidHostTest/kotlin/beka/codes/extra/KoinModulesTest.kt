package beka.codes.extra

import android.content.Context
import androidx.room.RoomDatabase
import beka.codes.extra.core.common.AppConfig
import beka.codes.extra.core.navigation.MerchantRoute
import beka.codes.extra.core.navigation.OtpRoute
import beka.codes.extra.core.navigation.ProductDetailsRoute
import beka.codes.extra.core.navigation.ResultRoute
import beka.codes.extra.di.appModule
import beka.codes.extra.di.coreModules
import beka.codes.extra.di.featureModules
import beka.codes.extra.di.sharedPlatformModule
import io.ktor.client.engine.HttpClientEngine
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.dsl.module
import org.koin.test.verify.verify
import kotlin.test.Test

/** Fails if any definition's constructor needs a type that no module provides. */
class KoinModulesTest {

    @OptIn(KoinExperimentalAPI::class)
    @Test
    fun allModulesResolve() {
        module {
            includes(listOf(appModule(AppConfig(isDebug = true)), sharedPlatformModule) + coreModules + featureModules)
        }.verify(
            extraTypes = listOf(
                // Provided by the platform at startup.
                Context::class,
                // Passed as Koin parameters by the screens (koinViewModel { parametersOf(route) }).
                ProductDetailsRoute::class,
                MerchantRoute::class,
                ResultRoute::class,
                OtpRoute::class,
                // Built by factory functions, not constructors.
                HttpClientEngine::class,
                RoomDatabase.Builder::class,
                // AppConfig's fields; verify() inspects constructors even of lambda definitions.
                Boolean::class,
            ),
        )
    }
}

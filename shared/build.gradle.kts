plugins {
    alias(libs.plugins.extra.kmpCompose)
    alias(libs.plugins.kotlinSerialization)
}

val featureModules = listOf(
    ":feature:home",
    ":feature:categories",
    ":feature:wishlist",
    ":feature:basket",
    ":feature:profile",
    ":feature:product",
    ":feature:merchant",
    ":feature:result",
    ":feature:auth",
    ":feature:checkout",
)
val coreModules = listOf(
    ":core:common",
    ":core:domain",
    ":core:mvi",
    ":core:network",
    ":core:database",
    ":core:datastore",
    ":core:designsystem",
    ":core:navigation",
)

kotlin {
    // `shared` is the umbrella module: it wires all features together and is the only iOS framework.
    listOf(iosArm64(), iosSimulatorArm64()).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }
    android {
        namespace = "beka.codes.extra.shared"
        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }.configure {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
    }
    sourceSets {
        commonMain.dependencies {
            (featureModules + coreModules).forEach { implementation(project(it)) }
            // initKoin(AppConfig) is called by the platform shells.
            api(project(":core:common"))

            api(project.dependencies.platform(libs.koin.bom))
            api(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.composeViewmodel)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.androidx.lifecycle.viewmodelNavigation3)
            implementation(libs.androidx.navigation3.ui)
            implementation(libs.kotlinx.serialization.json)
        }
        androidMain.dependencies {
            implementation(libs.koin.android)
        }
        getByName("androidHostTest").dependencies {
            implementation(libs.koin.test)
            implementation(libs.androidx.room.runtime)
            implementation(libs.ktor.client.core)
        }
        getByName("androidDeviceTest").dependencies {
            implementation(libs.androidx.testRunner)
        }
    }
}

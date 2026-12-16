plugins {
    alias(libs.plugins.extra.kmpCompose)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(libs.compose.materialIconsCore)
            api(libs.coil.compose)
            implementation(libs.coil.network.ktor)
            // The engine itself comes from :core:network, passed in by `App()`.
            implementation(libs.ktor.client.core)
        }
    }
}

compose.resources {
    // Common strings (tab labels, shared buttons) are used by every feature module.
    publicResClass = true
}

plugins {
    alias(libs.plugins.extra.kmpCompose)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(libs.compose.materialIconsCore)
            api(libs.coil.compose)
            implementation(libs.coil.network.ktor)
            implementation(libs.ktor.client.core)
        }
        androidMain.dependencies {
            implementation(libs.ktor.client.okhttp)
        }
        iosMain.dependencies {
            implementation(libs.ktor.client.darwin)
        }
    }
}

compose.resources {
    // Common strings (tab labels, shared buttons) are used by every feature module.
    publicResClass = true
}

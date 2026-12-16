plugins {
    alias(libs.plugins.extra.kmpCompose)
    alias(libs.plugins.kotlinSerialization)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(libs.androidx.navigation3.ui)
            implementation(libs.kotlinx.serialization.json)
        }
    }
}

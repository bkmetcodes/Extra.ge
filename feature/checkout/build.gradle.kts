plugins {
    alias(libs.plugins.extra.kmpFeature)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(libs.androidx.lifecycle.viewmodelNavigation3)
        }
    }
}

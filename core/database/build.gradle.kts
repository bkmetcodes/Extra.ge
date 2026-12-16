plugins {
    alias(libs.plugins.extra.kmpLibrary)
    alias(libs.plugins.extra.room)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(project(":core:common"))
            implementation(project.dependencies.platform(libs.koin.bom))
            implementation(libs.koin.core)
        }
    }
}

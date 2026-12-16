import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`
}

group = "beka.codes.extra.buildlogic"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
        // The plugins below are built with a newer Kotlin than the one Gradle embeds.
        freeCompilerArgs.add("-Xskip-metadata-version-check")
    }
}

dependencies {
    // compileOnly: the root build puts the real plugins on the classpath (see /build.gradle.kts).
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.compose.gradlePlugin)
    compileOnly(libs.composeCompiler.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
    compileOnly(libs.room.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("kmpLibrary") {
            id = libs.plugins.extra.kmpLibrary.get().pluginId
            implementationClass = "beka.codes.extra.buildlogic.KmpLibraryConventionPlugin"
        }
        register("kmpCompose") {
            id = libs.plugins.extra.kmpCompose.get().pluginId
            implementationClass = "beka.codes.extra.buildlogic.KmpComposeConventionPlugin"
        }
        register("kmpFeature") {
            id = libs.plugins.extra.kmpFeature.get().pluginId
            implementationClass = "beka.codes.extra.buildlogic.KmpFeatureConventionPlugin"
        }
        register("room") {
            id = libs.plugins.extra.room.get().pluginId
            implementationClass = "beka.codes.extra.buildlogic.RoomConventionPlugin"
        }
    }
}

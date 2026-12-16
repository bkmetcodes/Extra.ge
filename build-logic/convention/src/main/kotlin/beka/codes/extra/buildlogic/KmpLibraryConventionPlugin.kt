package beka.codes.extra.buildlogic

import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.ExtensionAware
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

/**
 * Base for every shared module: Kotlin Multiplatform with the Android (AGP KMP library) and iOS targets.
 * Each module's build file then only lists its own dependencies.
 */
class KmpLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply(libs.pluginId("kotlinMultiplatform"))
        pluginManager.apply(libs.pluginId("androidMultiplatformLibrary"))

        kmp.apply {
            iosArm64()
            iosSimulatorArm64()

            (this as ExtensionAware).extensions.configure<KotlinMultiplatformAndroidLibraryTarget>("android") {
                namespace = defaultNamespace
                compileSdk {
                    version = release(libs.version("android-compileSdk").toInt()) {
                        minorApiLevel = libs.version("android-compileSdkMinor").toInt()
                    }
                }
                minSdk = libs.version("android-minSdk").toInt()
                compilerOptions {
                    jvmTarget.set(JvmTarget.JVM_11)
                }
                withHostTest {}
            }

            compilerOptions {
                // expect/actual classes are used for platform services (Room constructor, launchers).
                freeCompilerArgs.add("-Xexpect-actual-classes")
            }
        }

        commonMainDependencies {
            implementation(libs.lib("kotlinx-coroutines-core"))
        }
        sourceSetDependencies("commonTest") {
            implementation(libs.lib("kotlin-test"))
            implementation(libs.lib("kotlinx-coroutines-test"))
        }
    }
}

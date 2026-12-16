package beka.codes.extra.buildlogic

import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.ExtensionAware
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.compose.ComposeExtension
import org.jetbrains.compose.resources.ResourcesExtension

/** A KMP module with Compose Multiplatform UI. */
class KmpComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply(KmpLibraryConventionPlugin::class.java)
        pluginManager.apply(libs.pluginId("composeMultiplatform"))
        pluginManager.apply(libs.pluginId("composeCompiler"))

        (kmp as ExtensionAware).extensions.configure<KotlinMultiplatformAndroidLibraryTarget>("android") {
            // Needed for Compose resources to be packaged on Android.
            androidResources { enable = true }
        }

        extensions.configure<ComposeExtension> {
            (this as ExtensionAware).extensions.configure<ResourcesExtension> {
                // e.g. beka.codes.extra.feature.home.resources.Res instead of a package derived from the project name.
                packageOfResClass = "$defaultNamespace.resources"
            }
        }

        commonMainDependencies {
            implementation(libs.lib("compose-runtime"))
            implementation(libs.lib("compose-foundation"))
            implementation(libs.lib("compose-material3"))
            implementation(libs.lib("compose-ui"))
            implementation(libs.lib("compose-components-resources"))
            implementation(libs.lib("compose-uiToolingPreview"))
        }
        sourceSetDependencies("androidMain") {
            implementation(libs.lib("compose-uiTooling"))
        }
        dependencies {
            add("androidRuntimeClasspath", libs.lib("compose-uiTooling"))
        }
    }
}

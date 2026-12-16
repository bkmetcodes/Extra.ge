package beka.codes.extra.buildlogic

import org.gradle.api.Plugin
import org.gradle.api.Project

/**
 * A feature module: Compose UI plus everything a feature is allowed to depend on.
 * Features depend on `:core:*` only, never on each other; they navigate through the keys in `:core:navigation`.
 */
class KmpFeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply(KmpComposeConventionPlugin::class.java)
        pluginManager.apply(libs.pluginId("kotlinSerialization"))

        commonMainDependencies {
            implementation(project(":core:common"))
            implementation(project(":core:domain"))
            implementation(project(":core:mvi"))
            implementation(project(":core:designsystem"))
            implementation(project(":core:navigation"))

            implementation(project.dependencies.platform(libs.lib("koin-bom")))
            implementation(libs.lib("koin-core"))
            implementation(libs.lib("koin-compose"))
            implementation(libs.lib("koin-composeViewmodel"))

            implementation(libs.lib("androidx-lifecycle-viewmodelCompose"))
            implementation(libs.lib("androidx-lifecycle-runtimeCompose"))
            implementation(libs.lib("androidx-navigation3-ui"))
            implementation(libs.lib("kotlinx-serialization-json"))
        }
    }
}

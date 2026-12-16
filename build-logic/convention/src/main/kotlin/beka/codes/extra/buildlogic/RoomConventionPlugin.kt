package beka.codes.extra.buildlogic

import androidx.room.gradle.RoomExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

/** Room KMP: KSP runs the Room compiler once per target. */
class RoomConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply(libs.pluginId("ksp"))
        pluginManager.apply(libs.pluginId("room"))

        extensions.configure<RoomExtension> {
            schemaDirectory("$projectDir/schemas")
        }

        commonMainDependencies {
            implementation(libs.lib("androidx-room-runtime"))
            implementation(libs.lib("androidx-sqlite-bundled"))
        }
        dependencies {
            listOf("kspAndroid", "kspIosArm64", "kspIosSimulatorArm64").forEach { config ->
                add(config, libs.lib("androidx-room-compiler"))
            }
        }
    }
}

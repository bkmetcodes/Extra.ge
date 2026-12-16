package beka.codes.extra.buildlogic

import org.gradle.api.Project
import org.gradle.api.artifacts.MinimalExternalModuleDependency
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.api.provider.Provider
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.plugin.KotlinDependencyHandler

internal val Project.libs: VersionCatalog
    get() = extensions.getByType<VersionCatalogsExtension>().named("libs")

internal fun VersionCatalog.lib(alias: String): Provider<MinimalExternalModuleDependency> =
    findLibrary(alias).orElseThrow { IllegalArgumentException("No library '$alias' in libs.versions.toml") }

internal fun VersionCatalog.version(alias: String): String =
    findVersion(alias).orElseThrow { IllegalArgumentException("No version '$alias' in libs.versions.toml") }.requiredVersion

internal fun VersionCatalog.pluginId(alias: String): String =
    findPlugin(alias).orElseThrow { IllegalArgumentException("No plugin '$alias' in libs.versions.toml") }.get().pluginId

internal val Project.kmp: KotlinMultiplatformExtension
    get() = extensions.getByType<KotlinMultiplatformExtension>()

internal fun Project.commonMainDependencies(block: KotlinDependencyHandler.() -> Unit) {
    kmp.sourceSets.getByName("commonMain").dependencies(block)
}

internal fun Project.sourceSetDependencies(sourceSet: String, block: KotlinDependencyHandler.() -> Unit) {
    kmp.sourceSets.getByName(sourceSet).dependencies(block)
}

/** `:feature:home` → `beka.codes.extra.feature.home`. */
internal val Project.defaultNamespace: String
    get() = "beka.codes.extra" + path.replace(':', '.').replace('-', '_')

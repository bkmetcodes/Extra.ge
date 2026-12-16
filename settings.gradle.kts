rootProject.name = "Extra.ge"

pluginManagement {
    includeBuild("build-logic")
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
    }
}

include(":androidApp")
include(":shared")

include(":core:common")
include(":core:mvi")
include(":core:network")
include(":core:database")
include(":core:datastore")
include(":core:domain")
include(":core:designsystem")
include(":core:navigation")

include(":feature:home")
include(":feature:categories")
include(":feature:wishlist")
include(":feature:basket")
include(":feature:profile")
include(":feature:product")
include(":feature:merchant")
include(":feature:result")
include(":feature:auth")
include(":feature:checkout")

pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "unsplash"

include(":app")
include(":core")
include(":domain-list")
include(":data-list")
include(":presentation-list")
include(":domain-detail")
include(":data-detail")
include(":presentation-detail")
include(":common-domain")
include(":common-data")
include(":common-presentation")
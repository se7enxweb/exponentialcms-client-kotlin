pluginManagement {
    repositories {
        google()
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

rootProject.name = "exponentialcms-client-kotlin"

// client: the library (earth.exponential:exponentialcms-client); sample-android: a tiny reader app built on it
include(":client", ":sample-android")

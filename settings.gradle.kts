pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    // downloads a JDK 11 toolchain when none is installed
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.9.0"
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

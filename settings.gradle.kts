pluginManagement {
    repositories {
        mavenCentral()
        google()
        gradlePluginPortal()
        maven("https://repo.repsy.io/mvn/mooncloak/public")
    }

    dependencyResolutionManagement {
        @Suppress("UnstableApiUsage")
        repositories {
            mavenCentral()
            google()
            maven("https://repo.repsy.io/mvn/mooncloak/public")
        }
    }

    includeBuild("build-logic")
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.9.0"
////                                                   # available:"0.10.0"
////                                                   # available:"1.0.0-rc-1"
////                                                   # available:"1.0.0"

    // See https://jmfayard.github.io/refreshVersions
    id("de.fayard.refreshVersions") version "0.60.5"
////                            # available:"0.60.6"

    // See build.gradle.kts file in root project folder for the rest of the plugins applied.
}

rootProject.name = "home"

includeBuild("build-logic")

include(":app:server")

include(":client:app:shared")
include(":client:app:android")
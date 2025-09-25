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
    includeBuild("build-plugins/gradle")
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"

    // See https://jmfayard.github.io/refreshVersions
    id("de.fayard.refreshVersions") version "0.60.6"

    // See build.gradle.kts file in root project folder for the rest of the plugins applied.
}

rootProject.name = "home"

includeBuild("build-logic")

include(":build-plugins:ksp")
include(":build-plugins:kotlin")

include(":shared")
include(":shared:contract")

include(":shared:port:network")
include(":shared:port:telemetry")
include(":shared:port:runtime")
include(":shared:port:storage")
include(":shared:port:validation")

include(":shared:adapter:telemetry-client")
include(":shared:adapter:telemetry-server")
include(":shared:adapter:storage:datastore:settings")
include(":shared:adapter:storage:datastore:redis")
include(":shared:adapter:storage:datastore:memory")

include(":client:library:media")
include(":client:library:game")
include(":client:core:ui")
include(":client:core:data")
include(":client:app:shared")
include(":client:app:android")

include(":server:backend")
include(":server:frontend")
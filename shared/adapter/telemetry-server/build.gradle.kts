@file:OptIn(ExperimentalKotlinGradlePluginApi::class)

import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi

plugins {
    kotlin("multiplatform")
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.serialization)
    id("build.plugins.gradle")
}

kotlin {
    applyDefaultHierarchyTemplate()
    explicitApi()

    androidTarget()

    jvm()

    @Suppress("OPT_IN_USAGE")
    wasmJs {
        browser {
            testTask {
                enabled = false
            }
        }

        binaries.executable()
    }

    iosX64()
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        all {
            // Disable warnings and errors related to these expected @OptIn annotations.
            // See: https://kotlinlang.org/docs/opt-in-requirements.html#module-wide-opt-in
            languageSettings.optIn("kotlin.RequiresOptIn")
            languageSettings.optIn("kotlin.time.ExperimentalTime")
        }

        val commonMain by getting {
            dependencies {
                implementation(project(":shared:port:telemetry"))

                implementation(libs.kotlinx.coroutines.core)
                implementation(libs.kotlinx.serialization.json)
                implementation(libs.kotlinx.datetime)

                implementation(libs.logback)

                implementation(libs.ktor.server.core)
                api(libs.ktor.server.call.logging)
            }
        }
    }

    compilerOptions {
        freeCompilerArgs.add("-Xexpect-actual-classes")
    }
}

android {
    namespace = "codes.chriskeenan.home.shared.adapter.telemetry-server"

    compileSdk = AppConstants.Android.compileSdkVersion

    defaultConfig {
        minSdk = AppConstants.Android.minSdkVersion
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
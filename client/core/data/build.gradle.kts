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
                api(libs.kotlinx.coroutines.core)
                api(libs.kotlinx.serialization.json)
                api(libs.kotlinx.datetime)

                api(libs.multiplatform.settings)
                implementation(libs.multiplatform.settings.serialization)
                implementation(libs.multiplatform.settings.no.arg)

                implementation(libs.kodetools.storagex.krud)
                api(libs.kodetools.storagex.keyvalue)
                implementation(libs.kodetools.storagex.keyvalue.cache)
                implementation(libs.kodetools.storagex.keyvalue.settings)

                api(libs.ktor.client.core)
                implementation(libs.ktor.client.content.negotiation)
                implementation(libs.ktor.serialization.kotlinx.json)
                implementation(libs.ktor.client.logging)

                // Network Utils - ktorfit
                api(libs.ktorfit.runtime)
                implementation(libs.ktorfit.converters.flow)
                implementation(libs.ktorfit.converters.response)
            }
        }

        val androidMain by getting {
            dependencies {
            }
        }

        val jvmMain by getting {
            dependencies {
            }
        }
    }

    compilerOptions {
        freeCompilerArgs.add("-Xexpect-actual-classes")
        freeCompilerArgs.add("-Xskip-prerelease-check")
    }
}

android {
    namespace = "codes.chriskeenan.home.client.core.data"

    compileSdk = AppConstants.Android.compileSdkVersion

    defaultConfig {
        minSdk = AppConstants.Android.minSdkVersion
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
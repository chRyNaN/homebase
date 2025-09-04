plugins {
    kotlin("multiplatform")
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.jetbrains.compose)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ktorfit)
    alias(libs.plugins.ksp)
}

kotlin {
    applyDefaultHierarchyTemplate()
    explicitApi()

    @Suppress("OPT_IN_USAGE")
    wasmJs {
        browser {
            testTask {
                enabled = false
            }
        }

        binaries.executable()
    }

    sourceSets {
        all {
            // Disable warnings and errors related to these expected @OptIn annotations.
            // See: https://kotlinlang.org/docs/opt-in-requirements.html#module-wide-opt-in
            languageSettings.optIn("kotlin.RequiresOptIn")
            languageSettings.optIn("kotlin.time.ExperimentalTime")
        }

        val commonMain by getting {
            dependencies {
                api(project(":client:core:data"))
                api(project(":client:core:ui"))

                api(libs.kotlinx.coroutines.core)
                api(libs.kotlinx.serialization.json)
                implementation(libs.kotlinx.datetime)

                api(compose.runtime)
                api(compose.foundation)
                api(compose.ui)
                api(compose.material3)
                api(compose.materialIconsExtended)
                api(compose.components.resources)

                // State Management - statex
                implementation(libs.androidx.lifecycle.viewmodel.compose)
                api(libs.kodetools.statex.container)

                implementation(libs.androidx.navigation)

                api(libs.image.coil.compose)

                implementation(libs.di.kotlin.inject)

                // Network Utils - ktorfit
                api(libs.ktorfit.runtime)
                implementation(libs.ktorfit.converters.flow)
                implementation(libs.ktorfit.converters.response)

                // HTTP Client - ktor
                api(libs.ktor.client.core)
                implementation(libs.ktor.client.content.negotiation)
                implementation(libs.ktor.serialization.kotlinx.json)
                implementation(libs.ktor.client.logging)
            }
        }

        val wasmJsMain by getting {
            dependencies {
                implementation(libs.ui.qrcode.qrose)
            }
        }
    }

    compilerOptions {
        freeCompilerArgs.add("-Xexpect-actual-classes")
        freeCompilerArgs.add("-Xskip-prerelease-check")
    }
}

dependencies {
    add("kspCommonMainMetadata", libs.di.kotlin.inject.ksp)
    add("kspWasmJs", libs.di.kotlin.inject.ksp)
}
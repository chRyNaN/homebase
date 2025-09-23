plugins {
    kotlin("multiplatform")
    alias(libs.plugins.android.library)
    alias(libs.plugins.jetbrains.compose)
    alias(libs.plugins.kotlin.compose)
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
                implementation(project(":shared:contract"))

                api(compose.runtime)
                api(compose.foundation)
                api(compose.ui)
                api(compose.material3)

                // State Management - statex
                api(libs.kodetools.statex.viewmodel)
            }
        }

        val androidMain by getting {
            dependencies {
                api(libs.kotlinx.coroutines.android)

                api(libs.compose.ui.tooling)
                api(libs.compose.ui.tooling.preview)
            }
        }

        val jvmMain by getting {
            dependencies {
                api(libs.kotlinx.coroutines.swing)

                api(compose.uiTooling)
                api(libs.compose.ui.tooling)
                api(libs.compose.ui.tooling.preview)
            }
        }
    }

    compilerOptions {
        freeCompilerArgs.add("-Xexpect-actual-classes")
        freeCompilerArgs.add("-Xskip-prerelease-check")
    }
}

android {
    namespace = "codes.chriskeenan.home.client.core.ui"

    compileSdk = AppConstants.Android.compileSdkVersion

    defaultConfig {
        minSdk = AppConstants.Android.minSdkVersion
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

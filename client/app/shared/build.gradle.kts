plugins {
    kotlin("multiplatform")
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.android.library)
    alias(libs.plugins.jetbrains.compose)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ktorfit)
    alias(libs.plugins.ksp)
    alias(libs.plugins.sqldelight)
    id("build.plugins.gradle")
}

kotlin {
    applyDefaultHierarchyTemplate()
    explicitApi()

    androidTarget()
    jvm()

    /* FIXME: Re-enable
    @Suppress("OPT_IN_USAGE")
    wasmJs {
        browser {
            testTask {
                enabled = false
            }
        }

        binaries.executable()
    }*/

    sourceSets {
        all {
            // Disable warnings and errors related to these expected @OptIn annotations.
            // See: https://kotlinlang.org/docs/opt-in-requirements.html#module-wide-opt-in
            languageSettings.optIn("kotlin.RequiresOptIn")
            languageSettings.optIn("kotlin.time.ExperimentalTime")
        }

        val commonMain by getting {
            dependencies {
                api(project(":shared"))
                api(project(":shared:contract"))
                api(project(":shared:port:network"))
                api(project(":shared:port:runtime"))
                api(project(":shared:port:storage"))
                api(project(":shared:port:telemetry"))
                api(project(":shared:port:validation"))
                api(project(":shared:adapter:telemetry-client"))
                api(project(":shared:adapter:storage:datastore:settings"))

                api(project(":client:core:data"))
                api(project(":client:core:ui"))
                api(project(":client:library:media"))
                api(project(":client:library:game"))

                api(libs.kotlinx.coroutines.core)
                api(libs.kotlinx.serialization.json)
                implementation(libs.kotlinx.datetime)

                api(compose.runtime)
                api(compose.foundation)
                api(compose.ui)
                implementation(compose.material3)
                implementation(compose.material3AdaptiveNavigationSuite)
                implementation(compose.materialIconsExtended)
                implementation(compose.components.resources)

                implementation(libs.window.size)

                // State Management - statex
                implementation(libs.kodetools.statex.viewmodel)

                api(libs.multiplatform.settings)
                implementation(libs.multiplatform.settings.serialization)
                implementation(libs.multiplatform.settings.no.arg)

                // Storage - storagex
                implementation(libs.kodetools.storagex.krud)
                api(libs.kodetools.storagex.keyvalue)
                implementation(libs.kodetools.storagex.keyvalue.cache)
                implementation(libs.kodetools.storagex.keyvalue.settings)
                implementation(libs.kodetools.storagex.sqldelight.core)

                implementation(libs.kodetools.compose.serialization)

                api(libs.ktor.client.core)
                implementation(libs.ktor.client.content.negotiation)
                implementation(libs.ktor.serialization.kotlinx.json)
                implementation(libs.ktor.client.logging)

                // Network Utils - ktorfit
                api(libs.ktorfit.runtime)
                implementation(libs.ktorfit.converters.flow)
                implementation(libs.ktorfit.converters.response)

                implementation(libs.di.kotlin.inject)

                api(libs.image.coil.compose)

                implementation(libs.androidx.navigation)

                // SQLDelight runtime
                implementation(libs.sqldelight.runtime)
                implementation(libs.sqldelight.coroutines.extensions)

                // Pagination
                implementation(libs.paging.common)
                implementation(libs.paging.compose)
            }
        }

        val androidMain by getting {
            dependencies {
                api(libs.kotlinx.coroutines.android)

                implementation(libs.compose.ui.tooling)
                implementation(libs.compose.ui.tooling.preview)

                api(libs.ktor.client.okhttp)

                implementation(libs.androidx.activity.ktx)

                implementation(libs.image.coil.gif)
                implementation(libs.image.coil.video)
                implementation(libs.image.coil.svg)
                implementation(libs.image.coil.okhttp)

                implementation(libs.androidx.browser)

                implementation(libs.androidx.camera.core)
                implementation(libs.androidx.camera.camera2)
                implementation(libs.androidx.camera.lifecycle)
                implementation(libs.androidx.camera.view)
                implementation(libs.androidx.camera.mlkit)

                implementation(libs.google.mlkit.barcode.scanner)

                // SQLDelight Android driver
                implementation(libs.sqldelight.driver.android)

                // Pagination
                implementation(libs.androidx.paging.runtime)
                implementation(libs.androidx.paging.compose)

                // OAuth
                implementation(libs.appauth.android)
            }
        }

        val jvmMain by getting {
            dependencies {
                api(libs.kotlinx.coroutines.swing)

                implementation(libs.compose.ui.tooling)
                implementation(libs.compose.ui.tooling.preview)

                implementation(libs.image.coil.okhttp)

                api(libs.ktor.client.okhttp)

                // SQLDelight JVM driver (SQLite via JDBC)
                implementation(libs.sqldelight.driver.jvm)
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
    add("kspAndroid", libs.di.kotlin.inject.ksp)
    add("kspJvm", libs.di.kotlin.inject.ksp)
    // FIXME: Re-enable: add("kspWasmJs", libs.di.kotlin.inject.ksp)

    // Android:
}

sqldelight {
    databases {
        create("HomeDatabase") {
            packageName.set("codes.chriskeenan.home.client.app.shared.data.local.db")
            // The schema and migration files will be placed under commonMain/sqldelight
        }
        create("UsersDatabase") {
            srcDirs("src/commonMain/sqldelight/users")
            packageName.set("codes.chriskeenan.home.client.app.shared.feature.users.data.local.db")
        }
    }
}

android {
    namespace = "codes.chriskeenan.home.client.app.shared"

    compileSdk = AppConstants.Android.compileSdkVersion

    defaultConfig {
        minSdk = AppConstants.Android.minSdkVersion
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

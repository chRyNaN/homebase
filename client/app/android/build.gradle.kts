plugins {
    kotlin("android")
    id("com.android.application")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.devtools.ksp")
}

kotlin {
    explicitApi()

    sourceSets {
        all {
            // Disable warnings and errors related to these expected @OptIn annotations.
            // See: https://kotlinlang.org/docs/opt-in-requirements.html#module-wide-opt-in
            languageSettings.optIn("kotlin.RequiresOptIn")
            languageSettings.optIn("kotlin.time.ExperimentalTime")
        }
    }
}

dependencies {
    implementation(project(":client:app:shared"))

    // Android support libraries.
    api(AndroidX.appCompat)

    implementation(AndroidX.core.splashscreen)

    // Coroutines Android Lifecycle
    implementation(AndroidX.lifecycle.runtime.ktx)

    implementation(AndroidX.activity.compose)

    implementation(compose.ui)

    implementation(libs.image.coil.compose)

    implementation(libs.di.kotlin.inject)
    ksp(libs.di.kotlin.inject.ksp)
}

android {
    namespace = "codes.chriskeenan.home.client.app.android"

    compileSdk = AppConstants.Android.compileSdkVersion

    defaultConfig {
        minSdk = AppConstants.Android.minSdkVersion
        targetSdk = AppConstants.Android.targetSdkVersion
        applicationId = "codes.chriskeenan.home.client.app.android"
        version = buildVariables.version
        versionCode = buildVariables.versionCode
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        manifestPlaceholders["appAuthRedirectScheme"] = "homebase"
    }

    buildFeatures {
        buildConfig = true
    }

    signingConfigs {
        create("playRelease") {
            //storeFile = project.rootProject.layout.projectDirectory.file(".keystore/upload-key.jks").asFile
            //storePassword = buildVariables.googlePlaySigningKeyStorePassword
            //keyAlias = buildVariables.googlePlaySigningKeyAlias
            //keyPassword = buildVariables.googlePlaySigningKeyPassword
        }
    }

    buildTypes {
        getByName("release") {
            proguardFiles(getDefaultProguardFile("proguard-android.txt"), "proguard-rules.pro")
        }

        getByName("debug") {
            // TODO: Re-enable debug app suffix: applicationIdSuffix = ".debug"
            isDebuggable = true
            isMinifyEnabled = false
        }
    }

    flavorDimensions += "store"

    productFlavors {
        val playSigningConfig = signingConfigs.getByName("playRelease")

        create("play") {
            dimension = "store"
            applicationIdSuffix = ".play"

            // FIXME: signingConfig = playSigningConfig

            resValue("string", "home_app_name", "Home Base")
        }

        create("direct") {
            dimension = "store"
            applicationIdSuffix = ".direct"

            resValue("string", "home_app_name", "Home Base")
        }

        create("galaxy") {
            dimension = "store"
            applicationIdSuffix = ".galaxy"

            resValue("string", "home_app_name", "Home Base")
        }

        create("fdroid") {
            dimension = "store"
            applicationIdSuffix = ".fdroid"

            resValue("string", "home_app_name", "Home Base")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }
}

tasks.withType<Jar> { duplicatesStrategy = DuplicatesStrategy.INHERIT }

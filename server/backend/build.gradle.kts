plugins {
    // Must use Kotlin JVM and NOT Kotlin Multiplatform. Ktor/application plugins do not work with Kotlin multiplatform (they won't find the main class).
    kotlin("jvm")
    kotlin("plugin.serialization")
    alias(libs.plugins.ksp)
    alias(libs.plugins.ktor)
}

kotlin {
    explicitApi()

    sourceSets {
        all {
            languageSettings.optIn("kotlin.RequiresOptIn")
        }
    }
}

dependencies {
    implementation(project(":shared"))

    // Coroutines
    // https://github.com/Kotlin/kotlinx.coroutines
    implementation(KotlinX.coroutines.core)

    // Time
    // https://github.com/Kotlin/kotlinx-datetime
    implementation(KotlinX.datetime)

    // Serialization
    // https://github.com/Kotlin/kotlinx.serialization
    implementation(KotlinX.serialization.json)

    // Ktor Server
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.netty)
    implementation(libs.ktor.server.auth)
    implementation(libs.ktor.server.call.logging)
    implementation(libs.ktor.server.cors)
    implementation(libs.ktor.server.caching.headers)
    implementation(libs.ktor.server.compression)
    implementation(libs.ktor.server.config.yaml)
    implementation(libs.ktor.server.content.negotiation)
    implementation(libs.ktor.server.default.headers)
    implementation(libs.ktor.server.double.receive)
    implementation(libs.ktor.server.forwarded.header)
    implementation(libs.ktor.server.hsts)
    implementation(libs.ktor.server.html.builder)
    implementation(libs.ktor.server.http.redirect)
    implementation(libs.ktor.server.rate.limit)
    implementation(libs.ktor.server.request.validation)
    implementation(libs.ktor.server.status.pages)

    implementation(libs.css.dsl)

    // Ktor Client
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.okhttp)
    implementation(libs.ktor.client.logging)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.serialization.kotlinx.json)

    implementation(libs.logback)

    // Dependency Injection - kotlin-inject
    implementation(libs.di.kotlin.inject)
    ksp(libs.di.kotlin.inject.ksp)

    // Media - Jellyfin
    implementation(libs.jellyfin)
}

application {
    // Replace with your actual entry point if different
    mainClass.set("codes.chriskeenan.home.server.backend.ApplicationKt")

    // Enable Ktor development mode for hot-friendly behavior and better diagnostics
    // TODO: Disable this before releasing
    applicationDefaultJvmArgs = listOf("-Dio.ktor.development=true")
}

tasks.withType<Jar> {
    manifest {
        attributes["Main-Class"] = "codes.chriskeenan.home.server.backend.ApplicationKt"
    }
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}
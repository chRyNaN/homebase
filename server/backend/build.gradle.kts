plugins {
    // Must use Kotlin JVM and NOT Kotlin Multiplatform. Ktor/application plugins do not work with Kotlin multiplatform (they won't find the main class).
    kotlin("jvm")
    kotlin("plugin.serialization")
    alias(libs.plugins.ksp)
    alias(libs.plugins.ktor)
    alias(libs.plugins.ktorfit)
    alias(libs.plugins.sqldelight)
    id("build.plugins.gradle")
}

kotlin {
    explicitApi()

    sourceSets {
        all {
            languageSettings.optIn("kotlin.RequiresOptIn")
        }
    }

    compilerOptions {
        freeCompilerArgs.add("-Xexpect-actual-classes")
        freeCompilerArgs.add("-Xcontext-parameters")
    }
}

dependencies {
    implementation(project(":shared"))
    implementation(project(":shared:contract"))
    implementation(project(":shared:port:network"))
    implementation(project(":shared:port:runtime"))
    implementation(project(":shared:port:storage"))
    implementation(project(":shared:port:telemetry"))
    implementation(project(":shared:port:validation"))

    implementation(project(":shared:adapter:telemetry-server"))
    api(project(":shared:adapter:storage:datastore:memory"))
    api(project(":shared:adapter:storage:datastore:redis"))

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
    implementation(libs.ktor.server.call.id)

    implementation(libs.css.dsl)

    // Ktor Client
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.okhttp)
    implementation(libs.ktor.client.logging)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.serialization.kotlinx.json)

    // Network Utils - ktorfit
    implementation(libs.ktorfit.runtime)
    implementation(libs.ktorfit.converters.flow)
    implementation(libs.ktorfit.converters.response)

    // Logging
    implementation(libs.logback)

    // Dependency Injection - kotlin-inject
    implementation(libs.di.kotlin.inject)
    ksp(libs.di.kotlin.inject.ksp)

    // Configuration
    implementation(libs.hoplite.core)
    implementation(libs.hoplite.yaml)
    implementation(libs.hoplite.json)
    implementation(libs.hoplite.hocon)
    implementation(libs.hoplite.toml)
    implementation(libs.hoplite.datetime)

    // Media - Jellyfin
    implementation(libs.jellyfin)

    // Passkeys - yubico-webauthn-server
    implementation(libs.webauthn.server)

    // Database - SQLDelight
    implementation(libs.sqldelight.runtime)
    implementation(libs.sqldelight.driver.jdbc)
    implementation(libs.sqldelight.coroutines.extensions)

    // Database Pooling - HikariCP
    implementation(libs.database.pooling.hikari)

    // Database Driver - PostgreSQL
    implementation(libs.database.driver.postgresql)

    // Email Validation
    implementation(libs.email.validator)

    // Phone Number Validation
    implementation(libs.phone.libphonenumber)

    // SMTP
    implementation(libs.smtp.simple.java.mail)


    // TESTING

    // Kotlin Testing
    testImplementation(libs.kotlin.test)

    // Server Testing
    testImplementation(libs.ktor.server.test.host)

}

application {
    // Replace with your actual entry point if different
    mainClass.set("codes.chriskeenan.home.server.backend.app.ApplicationKt")

    // Enable Ktor development mode for hot-friendly behavior and better diagnostics
    // TODO: Disable this before releasing
    applicationDefaultJvmArgs = listOf("-Dio.ktor.development=true")
}

tasks.withType<Jar> {
    manifest {
        attributes["Main-Class"] = "codes.chriskeenan.home.server.backend.app.ApplicationKt"
    }
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

sqldelight {
    databases {
        create("AuthenticationDatabase") {
            srcDirs("src/main/sqldelight/authentication")
            packageName.set("codes.chriskeenan.home.server.backend.feature.authentication.data.db")
            dialect(libs.sqldelight.postgresql.dialect)
        }
        create("AuthorizationDatabase") {
            srcDirs("src/main/sqldelight/authorization")
            packageName.set("codes.chriskeenan.home.server.backend.feature.authorization.data.db")
            dialect(libs.sqldelight.postgresql.dialect)
        }
        create("UsersDatabase") {
            srcDirs("src/main/sqldelight/users")
            packageName.set("codes.chriskeenan.home.server.backend.feature.users.data.db")
            dialect(libs.sqldelight.postgresql.dialect)
        }
        create("ListDatabase") {
            srcDirs("src/main/sqldelight/lists")
            packageName.set("codes.chriskeenan.home.server.backend.feature.lists.data.db")
            dialect(libs.sqldelight.postgresql.dialect)
        }
        create("StickyNoteDatabase") {
            srcDirs("src/main/sqldelight/sticky")
            packageName.set("codes.chriskeenan.home.server.backend.feature.sticky.data.db")
            dialect(libs.sqldelight.postgresql.dialect)
        }
        create("PushNotificationDatabase") {
            srcDirs("src/main/sqldelight/push")
            packageName.set("codes.chriskeenan.home.server.backend.feature.push.data.db")
            dialect(libs.sqldelight.postgresql.dialect)
        }
        create("NotificationDatabase") {
            srcDirs("src/main/sqldelight/notification")
            packageName.set("codes.chriskeenan.home.server.backend.feature.notification.data.db")
            dialect(libs.sqldelight.postgresql.dialect)
        }
    }
}

// --- Copy server:frontend WASM app into backend resources ---
// Configure which frontend build to use: -Pfrontend.build=dev | production (default: production)
val frontendProjectPath = ":server:frontend"
val frontendBuildType = providers.gradleProperty("frontend.build").orElse("production")

// Compose WASM distribution folders:
// - production: build/dist/wasmJs/productionExecutable
// - dev:        build/dist/wasmJs/developmentExecutable
val frontendDistRel = when (frontendBuildType.get()) {
    "dev" -> "dist/wasmJs/developmentExecutable"
    else -> "dist/wasmJs/productionExecutable"
}

val frontendBuildTaskName = when (frontendBuildType.get()) {
    "dev" -> "wasmJsBrowserDevelopmentWebpack"
    else -> "wasmJsBrowserDistribution"
}

val backendAppAssetsDir = layout.projectDirectory.dir("src/main/resources/assets/app")

tasks.register<Copy>("copyFrontendWasmToResources") {
    val frontend = project(frontendProjectPath)
    dependsOn(frontend.tasks.named(frontendBuildTaskName))

    from(frontend.layout.buildDirectory.dir(frontendDistRel))
    into(backendAppAssetsDir)

    // Optional: scrub previous files to avoid stale assets
    doFirst {
        delete(backendAppAssetsDir)
    }
}

tasks.named<ProcessResources>("processResources") {
    dependsOn("copyFrontendWasmToResources")
}

tasks.register<Delete>("cleanFrontendAppResources") {
    delete(backendAppAssetsDir)
}

tasks.named("clean") {
    dependsOn("cleanFrontendAppResources")
}
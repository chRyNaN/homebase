plugins {
    kotlin("jvm")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(11))
    }
}

val libs = the<VersionCatalogsExtension>().named("libs")
val kotlinVersion = libs.findVersion("kotlin").get().requiredVersion

dependencies {
    // Kotlin compiler embeddable to host compiler plugins
    implementation("org.jetbrains.kotlin:kotlin-compiler-embeddable:$kotlinVersion")
}

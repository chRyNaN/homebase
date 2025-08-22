plugins {
    `kotlin-dsl`
}

repositories {
    mavenCentral()
    google()
    gradlePluginPortal()
}

dependencies {
    implementation(Kotlin.stdlib)
    implementation(Kotlin.gradlePlugin)
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(11))
    }
}

gradlePlugin {
    plugins {
        create("build.plugins.gradle") {
            id = "build.plugins.gradle"
            implementationClass = "codes.chriskeenan.home.build.plugins.gradle.HomeKotlinPlugin"
            displayName = "Home Base Kotlin Build Plugin"
            description = "Plugin wrapper for Kotlin compiler plugins used in the project"
        }
    }
}

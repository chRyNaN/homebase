package codes.chriskeenan.home.build.plugins.gradle

import org.gradle.api.Plugin
import org.gradle.api.Project

/**
 * Minimal Gradle plugin placeholder. In future, this can configure Kotlin compiler
 * plugins or KSP processors for modules that apply it.
 */
class HomeKotlinPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        // No-op for now. Reserved for future build-time configuration.
    }
}
plugins {
    `kotlin-dsl`
}

dependencies {
    implementation(Kotlin.stdlib)
    implementation(Kotlin.gradlePlugin)

    implementation("com.mooncloak.kodetools.kenv:kenv-core:_")

    implementation("org.eclipse.jgit:org.eclipse.jgit:_")
}

gradlePlugin {
    plugins.register("home.variables") {
        id = "home.variables"
        implementationClass = "BuildVariablesPlugin"
    }
}
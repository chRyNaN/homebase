import com.mooncloak.kodetools.kenv.Kenv
import com.mooncloak.kodetools.kenv.properties
import org.gradle.api.Plugin
import org.gradle.api.Project
import java.io.File

abstract class BuildVariablesPlugin : Plugin<Project> {

    override fun apply(target: Project) {
        projectBuildVariables[target.name] = BuildVariables(
            kenv = Kenv {
                system()
                properties(file = target.rootProject.layout.projectDirectory.file("app.properties").asFile)
            },
            rootDir = target.rootProject.layout.projectDirectory.asFile
        )
    }
}

class BuildVariables internal constructor(
    private val kenv: Kenv,
    private val rootDir: File
) {

    val group: String
        get() = kenv["group"].value

    val version: String
        get() = kenv["appVersion"].value

    val versionCode: Int
        get() = gitCommitCount(rootDir)
}

val Project.buildVariables: BuildVariables
    get() {
        var variables = projectBuildVariables[this.name]

        if (variables == null) {
            this.logger.warn("The '${BuildVariablesPlugin::class.simpleName}' was not applied to project with name '${this.name}'. Attempting to load root project build variables.")
        }

        if (this != this.rootProject) {
            variables = projectBuildVariables[this.rootProject.name]
        }

        return variables
            ?: error("Failed to load required build variables. Make sure the '${BuildVariablesPlugin::class.simpleName}' is applied to the project.")
    }

private val projectBuildVariables = mutableMapOf<String, BuildVariables>()
package codes.chriskeenan.home.server.backend.feature

import codes.chriskeenan.home.server.backend.util.ApiVersion
import io.ktor.server.application.Application
import io.ktor.server.routing.Routing

public interface Feature {

    public val name: String

    public val path: String

    public val description: String? get() = null

    public fun Routing.installApi(version: ApiVersion)

    public fun Routing.installUi()

    public fun interface RegistryProvider {
        public fun provide(application: Application): List<Feature>
    }

    public companion object
}
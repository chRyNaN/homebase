package codes.chriskeenan.home.server.backend.feature

import codes.chriskeenan.home.server.backend.core.api.model.ApiVersion
import io.ktor.server.application.Application
import io.ktor.server.routing.Route
import io.ktor.server.routing.Routing

public interface Feature {

    public val name: String

    public val baseApiPath: String get() = ""

    public val description: String? get() = null

    public fun Routing.installRoot() {}

    public fun Routing.installApi(version: ApiVersion)

    public fun Routing.installUi() {}

    public fun Route.installWellKnown() {}

    public fun interface Registry {

        public fun get(): List<Feature>

        public companion object
    }

    public fun interface RegistryProvider {

        public fun provide(application: Application): List<Feature>

        public companion object
    }

    public companion object
}
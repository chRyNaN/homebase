package codes.chriskeenan.home.server.backend.feature

import codes.chriskeenan.home.server.backend.core.api.model.ApiVersion
import io.ktor.server.application.Application
import io.ktor.server.routing.Route
import io.ktor.server.routing.Routing

public interface BackendFeature {

    public val name: String

    public val baseApiPath: String get() = ""

    public val description: String? get() = null

    public fun Routing.installRoot() {}

    public fun Routing.installApi(version: ApiVersion)

    public fun Routing.installUi() {}

    public fun Route.installWellKnown() {}

    public fun interface Registry {

        public fun get(): List<BackendFeature>

        public companion object Companion
    }

    public fun interface RegistryProvider {

        public fun provide(application: Application): List<BackendFeature>

        public companion object Companion
    }

    public companion object Companion
}
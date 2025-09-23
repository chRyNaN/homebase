package codes.chriskeenan.home.server.backend.feature.users

import codes.chriskeenan.home.server.backend.feature.Feature
import codes.chriskeenan.home.server.backend.core.api.model.ApiVersion
import codes.chriskeenan.home.server.backend.core.route.install
import codes.chriskeenan.home.server.backend.feature.users.api.route.UsersApiRoutes
import io.ktor.server.routing.Route
import io.ktor.server.routing.Routing
import me.tatarka.inject.annotations.Inject

internal class UsersFeature @Inject internal constructor(
    private val usersApiRoutes: UsersApiRoutes,
) : Feature {

    override val name: String = "Users"

    override val baseApiPath: String = "users"

    override fun Routing.installRoot() {
    }

    override fun Route.installWellKnown() {
    }

    override fun Routing.installApi(version: ApiVersion) {
        install(usersApiRoutes)
    }

    override fun Routing.installUi() {
    }
}
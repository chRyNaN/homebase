package codes.chriskeenan.home.server.backend.feature.users

import codes.chriskeenan.home.server.backend.feature.Feature
import codes.chriskeenan.home.server.backend.core.api.model.ApiVersion
import io.ktor.server.routing.Route
import io.ktor.server.routing.Routing
import io.ktor.server.routing.route
import me.tatarka.inject.annotations.Inject

internal class UsersFeature @Inject internal constructor(
) : Feature {

    override val name: String = "Users"

    override val baseApiPath: String = "users"

    override fun Routing.installRoot() {
    }

    override fun Route.installWellKnown() {
    }

    override fun Routing.installApi(version: ApiVersion) {
        route("/users") {
        }

        route("user") {

        }
    }

    override fun Routing.installUi() {
    }
}
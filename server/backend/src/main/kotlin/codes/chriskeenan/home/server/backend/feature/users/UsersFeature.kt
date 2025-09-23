package codes.chriskeenan.home.server.backend.feature.users

import codes.chriskeenan.home.server.backend.app.config.feature.BackendFeatureConfig
import codes.chriskeenan.home.server.backend.feature.BackendFeature
import codes.chriskeenan.home.server.backend.core.api.model.ApiVersion
import codes.chriskeenan.home.server.backend.core.route.install
import codes.chriskeenan.home.server.backend.feature.users.api.route.UsersApiRoutes
import codes.chriskeenan.home.server.backend.feature.users.api.route.WebFingerRoute
import io.ktor.server.routing.Route
import io.ktor.server.routing.Routing
import me.tatarka.inject.annotations.Inject
import kotlin.reflect.KClass

internal class UsersFeature @Inject internal constructor(
    private val usersApiRoutes: UsersApiRoutes,
    private val webFingerRoute: WebFingerRoute,
) : BackendFeature {

    override val name: String = "Users"

    override val baseApiPath: String = "users"

    override fun <Config : BackendFeatureConfig> supportsConfiguration(configurationClass: KClass<Config>): Boolean =
        false

    override fun Routing.installRoot() {
    }

    override fun Route.installWellKnown() {
        install(webFingerRoute)
    }

    override fun Routing.installApi(version: ApiVersion) {
        install(usersApiRoutes)
    }

    override fun Routing.installUi() {
    }
}
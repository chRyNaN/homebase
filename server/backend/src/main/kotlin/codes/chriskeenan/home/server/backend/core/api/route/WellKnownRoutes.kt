package codes.chriskeenan.home.server.backend.core.api.route

import codes.chriskeenan.home.server.backend.core.route.RouteProvider
import codes.chriskeenan.home.server.backend.core.route.install
import codes.chriskeenan.home.server.backend.feature.BackendFeature
import codes.chriskeenan.home.server.backend.integration.nodeinfo.routes.NodeInfoRoute
import io.ktor.server.routing.Route
import me.tatarka.inject.annotations.Inject

internal class WellKnownRoutes @Inject internal constructor(
    private val featureProvider: BackendFeature.Registry,
    private val nodeInfoRoute: NodeInfoRoute,
) : RouteProvider {

    override fun Route.invoke() {
        install(nodeInfoRoute)

        featureProvider.getAll().forEach { feature ->
            feature.apply {
                installWellKnown()
            }
        }
    }
}
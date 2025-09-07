package codes.chriskeenan.home.server.backend.core.api.route

import codes.chriskeenan.home.server.backend.core.route.RouteProvider
import codes.chriskeenan.home.server.backend.core.route.install
import codes.chriskeenan.home.server.backend.feature.Feature
import codes.chriskeenan.home.server.backend.integration.nodeinfo.routes.NodeInfoRoute
import codes.chriskeenan.home.server.backend.integration.webfinger.route.WebFingerRoute
import io.ktor.server.routing.Route
import me.tatarka.inject.annotations.Inject

internal class WellKnownRoutes @Inject internal constructor(
    private val featureProvider: Feature.Registry,
    private val nodeInfoRoute: NodeInfoRoute,
    private val webFingerRoute: WebFingerRoute,
) : RouteProvider {

    override fun Route.invoke() {
        install(nodeInfoRoute)
        install(webFingerRoute)

        featureProvider.get().forEach { feature ->
            feature.apply {
                installWellKnown()
            }
        }
    }
}
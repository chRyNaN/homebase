package codes.chriskeenan.home.app.server.route

import codes.chriskeenan.home.app.server.feature.Feature
import io.ktor.server.routing.Routing
import io.ktor.server.routing.route

internal fun Routing.uiRoutes(features: List<Feature>) {
    features.forEach { feature ->
        route("/${feature.path.removePrefix("/")}") {
            feature.apply {
                installUi()
            }
        }
    }
}
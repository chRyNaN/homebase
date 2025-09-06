package codes.chriskeenan.home.server.backend.core.api.route

import codes.chriskeenan.home.server.backend.feature.Feature
import io.ktor.server.routing.Routing

internal fun Routing.uiRoutes(features: List<Feature>) {
    features.forEach { feature ->
        feature.apply {
            installUi()
        }
    }
}
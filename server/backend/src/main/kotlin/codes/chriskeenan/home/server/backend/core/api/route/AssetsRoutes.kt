package codes.chriskeenan.home.server.backend.core.api.route

import codes.chriskeenan.home.server.backend.core.route.RouteProvider
import io.ktor.server.http.content.staticResources
import io.ktor.server.routing.*
import me.tatarka.inject.annotations.Inject

internal class AssetsRoute @Inject internal constructor() : RouteProvider {

    override fun Route.invoke() {
        staticResources("/", "/assets/app")
        staticResources("/app", "/assets/app")
        staticResources("/composeResources", "assets/app/composeResources")
        staticResources("/assets", "assets")
        staticResources("/static", "assets")
    }
}
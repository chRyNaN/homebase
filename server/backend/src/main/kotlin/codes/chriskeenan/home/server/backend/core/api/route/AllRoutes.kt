package codes.chriskeenan.home.server.backend.core.api.route

import codes.chriskeenan.home.server.backend.core.route.RootRouteProvider
import codes.chriskeenan.home.server.backend.core.route.install
import codes.chriskeenan.home.server.backend.core.ui.route.indexPage
import io.ktor.server.routing.Routing
import me.tatarka.inject.annotations.Inject

public class AllRoutes @Inject internal constructor(
    private val assetRoutes: AssetsRoute,
    private val wellKnownRoutes: WellKnownRoutes,
) : RootRouteProvider {

    override fun Routing.invoke() {
        install(assetRoutes)
        install(wellKnownRoutes)
        indexPage()
    }
}
package codes.chriskeenan.home.app.server.route

import io.ktor.server.routing.Routing
import me.tatarka.inject.annotations.Inject

public class AllRoutes @Inject internal constructor(
    private val pages: PageRoutes,
    private val assetRoutes: AssetsRoute,
) : RootRouteProvider {

    override fun Routing.invoke() {
        install(pages)
        install(assetRoutes)
    }
}
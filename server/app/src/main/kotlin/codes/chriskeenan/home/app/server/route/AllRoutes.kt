package codes.chriskeenan.home.app.server.route

import codes.chriskeenan.home.app.server.core.ui.route.indexPage
import io.ktor.server.routing.Routing
import me.tatarka.inject.annotations.Inject

public class AllRoutes @Inject internal constructor(
    private val assetRoutes: AssetsRoute,
    private val usersRoutes: codes.chriskeenan.home.app.server.feature.users.routes.UsersRoutes,
) : RootRouteProvider {

    override fun Routing.invoke() {
        install(assetRoutes)
        indexPage()
    }
}
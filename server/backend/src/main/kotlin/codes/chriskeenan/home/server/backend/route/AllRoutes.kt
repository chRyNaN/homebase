package codes.chriskeenan.home.server.backend.route

import codes.chriskeenan.home.server.backend.core.ui.route.indexPage
import codes.chriskeenan.home.server.backend.feature.users.routes.UsersRoutes
import io.ktor.server.routing.Routing
import me.tatarka.inject.annotations.Inject

public class AllRoutes @Inject internal constructor(
    private val assetRoutes: AssetsRoute,
    private val usersRoutes: UsersRoutes,
) : RootRouteProvider {

    override fun Routing.invoke() {
        install(assetRoutes)
        indexPage()
    }
}
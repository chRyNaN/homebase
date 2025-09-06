package codes.chriskeenan.home.server.backend.core.api.route

import io.ktor.server.routing.*

/**
 * Represents a collection of associated [Route]s.
 */
public fun interface RouteProvider {

    /**
     * Install all of the [Route]s that this component contains.
     */
    public operator fun Route.invoke()

    public companion object
}

public fun interface RootRouteProvider {

    public operator fun Routing.invoke()

    public companion object
}

/**
 * Installs oll the [RouteProvider] defined by the provided [routes] implementation. This function
 * delegates to the [RouteProvider.install] function.
 */
@Suppress("NOTHING_TO_INLINE")
public inline fun Route.install(routes: RouteProvider) {
    routes.apply {
        invoke()
    }
}

/**
 * Installs oll the [RootRouteProvider] defined by the provided [rootRouteProvider] implementation.
 * This function delegates to the [RootRouteProvider.invoke] function.
 */
@Suppress("NOTHING_TO_INLINE")
public inline fun Routing.install(rootRouteProvider: RootRouteProvider) {
    rootRouteProvider.apply {
        invoke()
    }
}

/**
 * Installs oll the [RouteProvider] defined by the provided [routes] implementation. This function
 * delegates to the [RouteProvider.install] function.
 */
@Suppress("NOTHING_TO_INLINE")
public inline operator fun Route.plusAssign(routes: RouteProvider) {
    routes.apply {
        invoke()
    }
}

/**
 * Installs oll the [RootRouteProvider] defined by the provided [rootRouteProvider] implementation.
 * This function delegates to the [RootRouteProvider.invoke] function.
 */
@Suppress("NOTHING_TO_INLINE")
public inline operator fun Routing.plusAssign(rootRouteProvider: RootRouteProvider) {
    rootRouteProvider.apply {
        invoke()
    }
}
package codes.chriskeenan.home.app.server.feature

import io.ktor.server.routing.Routing

public interface Feature {

    public val name: String

    public val description: String? get() = null

    public fun Routing.installApi()

    public fun Routing.installUi()

    public companion object
}
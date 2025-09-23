package codes.chriskeenan.home.server.backend.feature.sticky.api.route

import codes.chriskeenan.home.server.backend.core.route.RouteProvider
import codes.chriskeenan.home.server.backend.feature.authentication.api.plugin.requireHomeBaseAuth
import codes.chriskeenan.home.server.backend.feature.sticky.domain.repository.StickyNoteRepository
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.route
import me.tatarka.inject.annotations.Inject

internal class StickyNoteRoutes @Inject internal constructor(
    private val stickyNoteRepository: StickyNoteRepository,
) : RouteProvider {

    override fun Route.invoke() {
        requireHomeBaseAuth {
            route("/sticky") {
                get("/note/{id}") {

                }

                delete("/note/{id}") {

                }

                get("/notes") {

                }
            }
        }
    }
}
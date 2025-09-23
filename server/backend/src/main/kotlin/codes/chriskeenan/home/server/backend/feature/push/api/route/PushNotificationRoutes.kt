package codes.chriskeenan.home.server.backend.feature.push.api.route

import codes.chriskeenan.home.server.backend.core.route.RouteProvider
import codes.chriskeenan.home.server.backend.feature.authentication.api.plugin.requireHomeBaseAuth
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import me.tatarka.inject.annotations.Inject

internal class PushNotificationRoutes @Inject internal constructor(

) : RouteProvider {

    override fun Route.invoke() {
        route("/push") {
            requireHomeBaseAuth {
                // Create or update a registration for a user
                post("/registration") {

                }

                // Delete a particular registration for a user
                delete("/registration/{registration_id}") {

                }

                // Delete all registrations for a user
                delete("/registration") {

                }

                // Retrieves necessary VAPID keys for web-based push notifications
                get("/webpush/vapid") {

                }
            }
        }
    }
}
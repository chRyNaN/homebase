package codes.chriskeenan.home.server.backend.core.route

import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.RoutingContext
import io.ktor.server.routing.options

/**
 * Installs the [Route.options] for this [Route], performing the optionally provided [block] of code, and then
 * returning the provided [status] as the response. By default, this enables CORS preflight client-side checks, by
 * always returning an [HttpStatusCode.OK] for the OPTIONS HTTP method (note the CORS plugin has to be installed
 * properly as well).
 */
public fun Route.preflight(
    status: HttpStatusCode = HttpStatusCode.OK,
    block: RoutingContext.() -> Unit = {}
) {
    // Required for the CORS plugin. Note that each endpoint will probably need to provide its own version of this to
    // allow client-side "preflight" checks.
    options {
        block.invoke(this)

        call.respond(status)
    }
}
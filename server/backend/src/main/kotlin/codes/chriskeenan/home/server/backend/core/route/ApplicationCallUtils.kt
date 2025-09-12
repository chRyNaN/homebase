package codes.chriskeenan.home.server.backend.core.route

import io.ktor.server.application.ApplicationCall
import io.ktor.server.util.url

public fun ApplicationCall.canonicalUrl(): String = this.url {
    parameters.clear()
}
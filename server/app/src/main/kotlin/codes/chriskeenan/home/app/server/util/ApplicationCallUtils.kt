package codes.chriskeenan.home.app.server.util

import io.ktor.server.application.ApplicationCall
import io.ktor.server.util.url

public fun ApplicationCall.canonicalUrl(): String = this.url {
    parameters.clear()
}
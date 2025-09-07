package codes.chriskeenan.home.server.backend.core.ui.route

import codes.chriskeenan.home.server.backend.core.ui.component.respondFrontendAppHtmlPage
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get

internal fun Routing.indexPage() {
    get("/") {
        call.respondFrontendAppHtmlPage()
    }
}
package codes.chriskeenan.home.app.server.core.ui.route

import codes.chriskeenan.home.app.server.core.ui.component.respondHtml
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get
import kotlinx.html.main
import kotlinx.html.p

internal fun Routing.indexPage() {
    get("/") {
        call.respondHtml(
            title = "Home Base"
        ) {
            main {
                p {
                    +"Welcome to Home Base!"
                }
            }
        }
    }
}
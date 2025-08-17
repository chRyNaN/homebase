package codes.chriskeenan.home.app.server.page

import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.content.TextContent
import io.ktor.http.withCharset
import io.ktor.server.application.*
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import kotlinx.html.HTML
import kotlinx.html.HtmlTagMarker
import kotlinx.html.Tag
import kotlinx.html.TagConsumer
import kotlinx.html.stream.appendHTML

public fun interface HTMLPage {

    @Suppress("FunctionName")
    public suspend fun HTML.Content(call: ApplicationCall)

    public companion object
}

public fun Route.page(
    path: String,
    status: HttpStatusCode = HttpStatusCode.OK,
    onCall: ApplicationCall.() -> Unit = {},
    logPageView: suspend ApplicationCall.(status: HttpStatusCode) -> Unit = {},
    page: HTMLPage
) {
    get(path) {
        onCall.invoke(this.call)

        this.call.respondPage(
            status = status,
            page = page,
            logPageView = logPageView
        )
    }
}

public fun Route.page(
    path: Regex,
    status: HttpStatusCode = HttpStatusCode.OK,
    onCall: ApplicationCall.() -> Unit = {},
    logPageView: suspend ApplicationCall.(status: HttpStatusCode) -> Unit = {},
    page: HTMLPage
) {
    get(path) {
        onCall.invoke(this.call)

        this.call.respondPage(
            status = status,
            page = page,
            logPageView = logPageView
        )
    }
}

public fun Route.page(
    status: HttpStatusCode = HttpStatusCode.OK,
    onCall: ApplicationCall.() -> Unit = {},
    logPageView: suspend ApplicationCall.(status: HttpStatusCode) -> Unit = {},
    page: HTMLPage
) {
    get {
        onCall.invoke(this.call)

        this.call.respondPage(
            status = status,
            page = page,
            logPageView = logPageView
        )
    }
}

public suspend fun ApplicationCall.respondPage(
    status: HttpStatusCode = HttpStatusCode.OK,
    logPageView: suspend ApplicationCall.(status: HttpStatusCode) -> Unit = {},
    page: HTMLPage
) {
    val text = buildString {
        append("<!DOCTYPE html>\n")

        page.apply {
            appendHTML().htmlSuspending {
                Content(call = this@respondPage)
            }
        }
    }

    logPageView(status)

    respond(
        message = TextContent(
            text = text,
            contentType = ContentType.Text.Html.withCharset(Charsets.UTF_8),
            status = status
        )
    )
}

@HtmlTagMarker
internal suspend fun <T, C : TagConsumer<T>> C.htmlSuspending(
    namespace: String? = null,
    block: suspend HTML.() -> Unit = {}
): T = HTML(
    initialAttributes = kotlinx.html.emptyMap,
    consumer = this,
    namespace = namespace
).visitAndFinalizeSuspending(
    consumer = this,
    block = block
)

internal suspend fun <T : Tag, R> T.visitAndFinalizeSuspending(
    consumer: TagConsumer<R>,
    block: suspend T.() -> Unit
): R = visitTagAndFinalizeSuspending(
    consumer = consumer,
    block = block
)

internal suspend fun <T : Tag, R> T.visitTagAndFinalizeSuspending(
    consumer: TagConsumer<R>,
    block: suspend T.() -> Unit
): R {
    if (this.consumer !== consumer) {
        throw IllegalArgumentException("Wrong exception")
    }

    visitTagSuspending(block)

    return consumer.finalize()
}

internal suspend fun <T : Tag> T.visitTagSuspending(block: suspend T.() -> Unit) {
    consumer.onTagStart(this)
    this.block()
    consumer.onTagEnd(this)
}
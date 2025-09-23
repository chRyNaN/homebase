package codes.chriskeenan.home.server.backend.core.api.model

import codes.chriskeenan.home.shared.contract.ApiErrorBody
import codes.chriskeenan.home.shared.contract.ApiSuccessBody
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.ApplicationCall
import io.ktor.server.response.respond
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

public suspend inline fun <reified T : Any> ApplicationCall.respondApiSuccess(
    data: T,
    status: HttpStatusCode = HttpStatusCode.OK,
) {
    this.respond(
        status = status,
        message = ApiSuccessBody(
            data = data,
        )
    )
}

@OptIn(ExperimentalTime::class)
public suspend inline fun ApplicationCall.respondApiError(
    status: HttpStatusCode,
    type: String = "about:blank",
    title: String? = null,
    detail: String? = null,
    instance: String? = null,
    timestamp: Instant? = null,
    help: String? = null,
    signature: String? = null
) {
    this.respond(
        status = status,
        message = ApiErrorBody(
            type = type,
            title = title,
            detail = detail,
            status = status.value,
            instance = instance,
            timestamp = timestamp,
            help = help,
            signature = signature,
        )
    )
}
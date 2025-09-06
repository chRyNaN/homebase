package codes.chriskeenan.home.server.backend.integration.webfinger.route

import codes.chriskeenan.home.server.backend.feature.users.domain.usecase.GetUserApiLinkUseCase
import codes.chriskeenan.home.server.backend.feature.users.domain.usecase.GetUserProfileLinkUseCase
import codes.chriskeenan.home.server.backend.integration.webfinger.data.JrdDto
import codes.chriskeenan.home.server.backend.integration.webfinger.data.JrdLinkDto
import codes.chriskeenan.home.server.backend.integration.webfinger.domain.model.ResolveWebFingerResourceResult
import codes.chriskeenan.home.server.backend.integration.webfinger.domain.usecase.ResolveWebFingerResourceUseCase
import codes.chriskeenan.home.server.backend.core.api.route.RouteProvider
import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import me.tatarka.inject.annotations.Inject

internal class WebFingerRoute @Inject internal constructor(
    private val resolveWebFingerResource: ResolveWebFingerResourceUseCase,
    private val getUserProfileLink: GetUserProfileLinkUseCase,
    private val getUserApiLink: GetUserApiLinkUseCase,
) : RouteProvider {

    override fun Route.invoke() {
        // /.well-known/webfinger → WebFinger JRD discovery (RFC 7033)
        get("/.well-known/webfinger") {
            val resource = call.request.queryParameters["resource"]
            if (resource.isNullOrBlank()) {
                return@get call.respond(
                    HttpStatusCode.BadRequest,
                    "Missing 'resource' query parameter"
                )
            }

            when (val result = resolveWebFingerResource(resource)) {
                is ResolveWebFingerResourceResult.NotFound -> {
                    call.respond(HttpStatusCode.NotFound)
                }

                is ResolveWebFingerResourceResult.Error -> {
                    call.respond(
                        HttpStatusCode.BadRequest,
                        result.message
                    )
                }

                is ResolveWebFingerResourceResult.Found -> {
                    // e.g., "acct:alice@example.com"
                    val subject = result.subject
                    val userApiUrl = getUserApiLink(
                        hostUri = result.hostUri.toString(),
                        username = result.localPart,
                    )
                    val profileHtml = getUserProfileLink(
                        hostUri = result.hostUri.toString(),
                        username = result.localPart,
                    )

                    val jrd = JrdDto(
                        subject = subject,
                        aliases = listOf(profileHtml),
                        properties = emptyMap(),
                        links = listOf(
                            // Canonical representation for your user in Homebase
                            JrdLinkDto(
                                rel = "self",
                                type = "application/homebase+json",
                                href = userApiUrl
                            ),
                            // Optional human-facing profile page
                            JrdLinkDto(
                                rel = "http://webfinger.net/rel/profile-page",
                                type = "text/html",
                                href = profileHtml
                            )
                        )
                    )

                    call.respond(jrd)
                }
            }
        }
    }
}
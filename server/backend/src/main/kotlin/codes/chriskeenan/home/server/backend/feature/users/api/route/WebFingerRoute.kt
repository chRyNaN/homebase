package codes.chriskeenan.home.server.backend.feature.users.api.route

import codes.chriskeenan.home.server.backend.core.route.RouteProvider
import codes.chriskeenan.home.server.backend.feature.users.api.model.WebFingerDto
import codes.chriskeenan.home.server.backend.feature.users.api.model.WebFingerLinkDto
import codes.chriskeenan.home.server.backend.feature.users.domain.usecase.GetUserApiLinkUseCase
import codes.chriskeenan.home.server.backend.feature.users.domain.usecase.GetUserProfileLinkUseCase
import codes.chriskeenan.home.server.backend.feature.users.domain.model.ResolveWebFingerResourceResult
import codes.chriskeenan.home.server.backend.feature.users.domain.usecase.ResolveWebFingerResourceUseCase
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
                    HttpStatusCode.Companion.BadRequest,
                    "Missing 'resource' query parameter"
                )
            }

            when (val result = resolveWebFingerResource(resource)) {
                is ResolveWebFingerResourceResult.NotFound -> {
                    call.respond(HttpStatusCode.Companion.NotFound)
                }

                is ResolveWebFingerResourceResult.Error -> {
                    call.respond(
                        HttpStatusCode.Companion.BadRequest,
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

                    val jrd = WebFingerDto(
                        subject = subject,
                        aliases = listOf(profileHtml),
                        properties = emptyMap(),
                        links = listOf(
                            // Canonical representation for your user in Homebase
                            WebFingerLinkDto(
                                rel = "self",
                                type = "application/homebase+json",
                                href = userApiUrl
                            ),
                            // Optional human-facing profile page
                            WebFingerLinkDto(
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
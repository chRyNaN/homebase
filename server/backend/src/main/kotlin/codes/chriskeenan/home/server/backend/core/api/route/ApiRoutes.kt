package codes.chriskeenan.home.server.backend.core.api.route

import codes.chriskeenan.home.server.backend.feature.BackendFeature
import codes.chriskeenan.home.server.backend.core.api.model.ApiVersion
import codes.chriskeenan.home.server.backend.core.route.preflight
import codes.chriskeenan.home.server.backend.feature.authentication.api.session.AuthenticationSession
import io.ktor.http.CacheControl
import io.ktor.http.content.CachingOptions
import io.ktor.server.plugins.cachingheaders.CachingHeaders
import io.ktor.server.plugins.cors.routing.CORS
import io.ktor.server.routing.Routing
import io.ktor.server.routing.route

internal fun Routing.apiRoutes(
    features: List<BackendFeature>
) {
    route("/api") {
        install(CORS) {
            // Allow any host to access these APIs. This allows the requests to work for any
            // client that is authorized. This is normal for an API server. Since these API
            // endpoints will be accessed from client apps anyway.
            anyHost()

            allowHeader(AuthenticationSession.HEADER)
            exposeHeader(AuthenticationSession.HEADER)
        }

        // Required for the CORS plugin. Note that this may be required on all API routes that require preflight
        // checks.
        preflight()

        // Installs caching HTTP headers for the API routes.
        // https://ktor.io/docs/server-caching-headers.html#configure
        install(CachingHeaders) {
            options { _, _ ->
                // Arbitrarily chosen time for caching requests: 10 minutes
                CachingOptions(CacheControl.MaxAge(maxAgeSeconds = 600))
            }
        }

        ApiVersion.entries.forEach { version ->
            if (version.path.isBlank()) {
                features.forEach { feature ->
                    feature.handleApiInstallation(version)
                }
            } else {
                route(version.path) {
                    features.forEach { feature ->
                        feature.handleApiInstallation(version)
                    }
                }
            }
        }
    }
}

@Suppress("CONTEXT_RECEIVERS_DEPRECATED")
context(routing: Routing)
private fun BackendFeature.handleApiInstallation(version: ApiVersion) {
    if (this.baseApiPath.isNotBlank()) {
        routing.apply {
            route(baseApiPath) {
                installApi(version)
            }
        }
    } else {
        routing.apply {
            installApi(version)
        }
    }
}
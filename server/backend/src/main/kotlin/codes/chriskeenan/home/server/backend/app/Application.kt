package codes.chriskeenan.home.server.backend.app

import codes.chriskeenan.home.server.backend.app.plugin.ApplicationDependencyInjection
import codes.chriskeenan.home.server.backend.app.plugin.applicationDependencies
import codes.chriskeenan.home.server.backend.app.plugin.dataCreepProtectionRoutes
import codes.chriskeenan.home.server.backend.app.plugin.installRateLimiting
import codes.chriskeenan.home.server.backend.core.route.install
import codes.chriskeenan.home.server.backend.feature.authentication.api.plugin.homeBase
import codes.chriskeenan.home.server.backend.feature.authentication.api.session.AuthenticationSession
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.Authentication
import io.ktor.server.netty.EngineMain
import io.ktor.server.plugins.cachingheaders.CachingHeaders
import io.ktor.server.plugins.callid.CallId
import io.ktor.server.plugins.callid.callIdMdc
import io.ktor.server.plugins.callid.generate
import io.ktor.server.plugins.calllogging.CallLogging
import io.ktor.server.plugins.compression.Compression
import io.ktor.server.plugins.compression.gzip
import io.ktor.server.plugins.compression.identity
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.plugins.defaultheaders.DefaultHeaders
import io.ktor.server.plugins.doublereceive.DoubleReceive
import io.ktor.server.plugins.forwardedheaders.ForwardedHeaders
import io.ktor.server.plugins.forwardedheaders.XForwardedHeaders
import io.ktor.server.plugins.hsts.HSTS
import io.ktor.server.plugins.httpsredirect.HttpsRedirect
import io.ktor.server.plugins.requestvalidation.RequestValidation
import io.ktor.server.plugins.statuspages.StatusPages
import io.ktor.server.request.path
import io.ktor.server.response.respond
import io.ktor.server.routing.routing
import io.ktor.server.sessions.Sessions
import io.ktor.server.sessions.header
import io.netty.handler.codec.compression.StandardCompressionOptions.deflate
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlin.time.ExperimentalTime

public fun main(args: Array<String>): Unit = EngineMain.main(args)

@OptIn(ExperimentalTime::class)
public fun Application.applicationModule(
    coroutineScope: CoroutineScope = CoroutineScope(this.coroutineContext + SupervisorJob())
) {
    install(ApplicationDependencyInjection) {
        this.coroutineScope = coroutineScope
    }

    install(Authentication) {
        homeBase(
            application = this@applicationModule,
        )
    }

    // Sets up content negotiation with JSON support.
    // https://ktor.io/docs/serialization.html
    install(ContentNegotiation) {
        json(this@applicationModule.applicationDependencies.json)
    }

    // Installs request validation which enforces the type structure of incoming requests.
    // https://ktor.io/docs/request-validation.html
    install(RequestValidation)

    // Adds default header values to HTTP Responses, such as the standard Server and Date headers.
    // https://ktor.io/docs/default-headers.html
    install(DefaultHeaders) {
        header("X-Frame-Options", "SAMEORIGIN")
    }

    // If this API server instance sits behind a reverse proxy (most likely will), then these plugins forward the
    // original HTTP request headers to this API server. These headers provide data about the original request, like if
    // it was an HTTP or HTTPS request. **Note:** If this server instance is not placed behind a reverse proxy, then it
    // is not recommended to install these.
    // https://ktor.io/docs/forward-headers.html
    install(ForwardedHeaders)
    install(XForwardedHeaders)

    // This plugin will force HTTP calls to be redirected to use HTTPS by responding with a `301` redirect HTTP status
    // code. **Note:** If this API server instance is accessed via a reverse proxy, then the forwarded headers plugins
    // will need to be installed to prevent a redirect loop.
    // https://ktor.io/docs/https-redirect.html
    if (!developmentMode) {
        // Don't apply during development, so that we can test without forcing HTTPS redirects in our browser.
        install(HttpsRedirect)

        // Adds required HTTP Strict Transport Security headers to the request according to RFC 697.
        // https://ktor.io/docs/server-hsts.html#add_dependencies
        install(HSTS)
    }

    // Adds support to invoke the `receive` function on an incoming request more than once. This allows different
    // plugins to receive the request body content for handling. Without this plugin, an exception will be thrown if a
    // request body is attempted to be read more than once.
    // https://ktor.io/docs/server-double-receive.html#install_plugin
    install(DoubleReceive)

    // Installs support for compression so that requests and responses can be smaller data sizes for sending.
    // https://ktor.io/docs/server-compression.html
    install(Compression) {
        deflate()
        gzip()
        identity()
    }

    // Cache-Control headers
    // https://ktor.io/docs/server-caching-headers.html
    install(CachingHeaders)

    installRateLimiting()

    // Centralized error handling
    // https://ktor.io/docs/status-pages.html
    install(StatusPages) {
        exception<Throwable> { call, cause ->
            // Map unhandled exceptions to 500; customize/log as needed
            call.application.environment.log.error("Unhandled exception on '${call.request.path()}'", cause)
            call.respond(HttpStatusCode.InternalServerError)
        }
    }

    install(Sessions) {
        header<AuthenticationSession>(AuthenticationSession.HEADER)
    }

    install(CallLogging) {
        callIdMdc("call-id")
    }

    install(CallId) {
        retrieveFromHeader(HttpHeaders.XRequestId)
        generate()
    }

    routing {
        install(this@applicationModule.applicationDependencies.allRoutes)

        dataCreepProtectionRoutes()
    }
}
package codes.chriskeenan.home.server.backend.app.plugin

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.plugins.ratelimit.RateLimit
import io.ktor.server.plugins.ratelimit.RateLimitName
import io.ktor.server.plugins.ratelimit.rateLimit
import io.ktor.server.response.respond
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get
import kotlin.time.Duration.Companion.seconds

internal fun Application.installRateLimiting() {
    install(RateLimit) {
        register(RateLimitName(RATE_LIMIT_NAME_DATA_CREEPS)) {
            rateLimiter(limit = 2, refillPeriod = 60.seconds)
            requestKey { call ->
                call.request.local.remoteAddress
            }
        }
    }
}

// There was a lot of traffic coming from a malicious user, pinging "*.php" endpoints to look for vulnerabilities.
// Luckily, we don't use PHP, but they are looking for any vulnerability which is scary. Unfortunately, there is no
// real way to prevent them from accessing the public endpoints - just make sure that our server is protected, and we
// don't expose anything. However, these requests are polluting the logs. So, applying rate limiting here in an attempt
// to prevent too many requests from their crawler script. This won't prevent DDOS attacks (we rely on other tools like
// load balancers to help us with that), but the point is to try and thwart too many of these annoying requests at
// once.
internal const val RATE_LIMIT_NAME_DATA_CREEPS = "data_creeps"

/**
 * Installs rate-limited routes for protection against malicious users, in an attempt to thwart too many requests at
 * once.
 */
internal fun Routing.dataCreepProtectionRoutes() {
    rateLimit(RateLimitName(RATE_LIMIT_NAME_DATA_CREEPS)) {
        get("/*.{php}") {
            call.respond(HttpStatusCode.NotFound)
        }
    }
}
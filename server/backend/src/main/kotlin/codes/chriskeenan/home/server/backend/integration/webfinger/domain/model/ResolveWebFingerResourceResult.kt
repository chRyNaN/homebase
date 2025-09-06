package codes.chriskeenan.home.server.backend.integration.webfinger.domain.model

import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserOrUserAlias
import java.net.URI

/**
 * Resolves a WebFinger resource value like "acct:user@example.com" into a public user,
 * following RFC 7033 semantics for the acct: scheme.
 *
 * Parsing/validation is centralized here (kept out of the route).
 */
internal sealed interface ResolveWebFingerResourceResult {
    data class Found(
        val subject: String,
        val localPart: String,
        val host: String,
        val hostUri: URI,
        val userOrUserAlias: UserOrUserAlias,
    ) : ResolveWebFingerResourceResult

    data class NotFound(val reason: String? = null) : ResolveWebFingerResourceResult

    data class Error(val message: String) : ResolveWebFingerResourceResult
}
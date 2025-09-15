package codes.chriskeenan.home.server.backend.integration.webfinger.domain.usecase

import codes.chriskeenan.home.server.backend.core.data.HostProvider
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserVisibility
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserOrUserAlias
import codes.chriskeenan.home.server.backend.feature.users.domain.usecase.GetUserOrUserAliasByUsernameUseCase
import codes.chriskeenan.home.server.backend.integration.webfinger.domain.model.ResolveWebFingerResourceResult
import me.tatarka.inject.annotations.Inject

/**
 * Default implementation of ResolveWebFingerResourceUseCase that:
 * - requires "acct:localpart@host"
 * - host must match the current host (no cross-host referrals)
 * - looks up public users (and aliases) via UserDirectory
 */
internal class ResolveWebFingerResourceUseCase @Inject internal constructor(
    private val hostProvider: HostProvider,
    private val getUserOrUserAliasByUsernameUseCase: GetUserOrUserAliasByUsernameUseCase,
) {

    suspend operator fun invoke(resource: String): ResolveWebFingerResourceResult {
        // Only acct: scheme per WebFinger common practice (ActivityPub-style). Extend if needed.
        val (scheme, rest) = resource.split(":", limit = 2).let {
            if (it.size != 2) return ResolveWebFingerResourceResult.Error("Invalid resource format")
            it[0] to it[1]
        }

        if (scheme != "acct") {
            return ResolveWebFingerResourceResult.Error("Unsupported resource scheme: $scheme")
        }

        val atIdx = rest.lastIndexOf('@')
        if (atIdx <= 0 || atIdx == rest.lastIndex) {
            return ResolveWebFingerResourceResult.Error("Invalid acct URI")
        }

        val localPart = rest.substring(0, atIdx).removePrefix("@").trim()
        val domain = rest.substring(atIdx + 1).trim().lowercase()

        if (localPart.isEmpty()) {
            return ResolveWebFingerResourceResult.Error("Empty local-part")
        }

        if (localPart.contains('@')) {
            return ResolveWebFingerResourceResult.Error("Invalid username. Local-part contains '@'")
        }

        val userOrUserAlias = getUserOrUserAliasByUsernameUseCase(
            localPart = localPart,
            host = domain,
        ) ?: return ResolveWebFingerResourceResult.NotFound()

        val hostUri = hostProvider.get()
        val host = when (userOrUserAlias) {
            is UserOrUserAlias.User -> hostUri.host
            is UserOrUserAlias.UserAlias -> userOrUserAlias.value.domainId ?: hostUri.host
        }
        // Require host match for this server; reject cross-host queries to avoid SSRF/referral issues
        if (!domain.equals(host, ignoreCase = true)) {
            return ResolveWebFingerResourceResult.NotFound()
        }

        val isPublic = when (userOrUserAlias) {
            is UserOrUserAlias.User -> userOrUserAlias.value.visibility == UserVisibility.PUBLIC
            is UserOrUserAlias.UserAlias -> userOrUserAlias.value.visibility == UserVisibility.PUBLIC
        }
        if (!isPublic) {
            return ResolveWebFingerResourceResult.NotFound()
        }

        val username = when (userOrUserAlias) {
            is UserOrUserAlias.User -> userOrUserAlias.value.username
            is UserOrUserAlias.UserAlias -> userOrUserAlias.value.localPart
        }

        // Normalize subject as acct:localpart@host
        val subject = "acct:${username.lowercase()}@$host"

        return ResolveWebFingerResourceResult.Found(
            subject = subject,
            localPart = localPart,
            host = host,
            hostUri = hostUri,
            userOrUserAlias = userOrUserAlias,
        )
    }
}
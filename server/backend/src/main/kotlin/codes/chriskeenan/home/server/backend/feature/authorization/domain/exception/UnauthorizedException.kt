package codes.chriskeenan.home.server.backend.feature.authorization.domain.exception

import codes.chriskeenan.home.server.backend.feature.authorization.domain.AuthorizationService

/**
 * Thrown by [AuthorizationService.require] when a permission check denies access.
 *
 * Map this to an HTTP 403 Forbidden or equivalent in your transport layer.
 */
public class UnauthorizedException(message: String? = null) : IllegalStateException(message)
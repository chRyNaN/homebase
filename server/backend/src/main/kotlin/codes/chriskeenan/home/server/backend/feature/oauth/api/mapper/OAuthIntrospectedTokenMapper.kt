package codes.chriskeenan.home.server.backend.feature.oauth.api.mapper

import codes.chriskeenan.home.server.backend.feature.oauth.domain.model.OAuthIntrospectedToken
import codes.chriskeenan.home.server.backend.feature.oauth.api.model.OAuthIntrospectionResponseDto
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
internal fun OAuthIntrospectionResponseDto.toOAuthIntrospectedToken(
    token: String,
): OAuthIntrospectedToken = OAuthIntrospectedToken(
    token = token,
    active = this.active ?: false,
    scopes = this.scope?.split(" ") ?: emptyList(),
    userId = this.sub,
    tokenType = this.tokenType,
    clientId = this.clientId,
    expiresAt = this.exp?.let { Instant.fromEpochSeconds(it) },
    issuedAt = this.iat?.let { Instant.fromEpochSeconds(it) },
    startsAt = this.nbf?.let { Instant.fromEpochSeconds(it) },
    subject = this.sub,
    audience = this.aud,
    issuer = this.iss,
    tokenId = this.jti,
)
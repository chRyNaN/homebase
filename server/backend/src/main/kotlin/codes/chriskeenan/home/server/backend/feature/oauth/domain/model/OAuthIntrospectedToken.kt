package codes.chriskeenan.home.server.backend.feature.oauth.domain.model

import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
public data class OAuthIntrospectedToken public constructor(
    public val token: String,
    public val active: Boolean,
    public val scopes: List<String> = emptyList(),
    public val userId: String? = null,
    public val tokenType: String? = null,
    public val clientId: String? = null,
    public val expiresAt: Instant? = null,
    public val issuedAt: Instant? = null,
    public val startsAt: Instant? = null,
    public val subject: String? = null,
    public val audience: String? = null,
    public val issuer: String? = null,
    public val tokenId: String? = null,
)
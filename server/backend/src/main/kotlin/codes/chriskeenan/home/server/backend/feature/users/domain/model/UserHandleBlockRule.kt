package codes.chriskeenan.home.server.backend.feature.users.domain.model

import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
public data class UserHandleBlockRule public constructor(
    public val id: String,
    public val phrase: String,
    public val matchType: MatchType = MatchType.EXACT,
    public val isCaseSensitive: Boolean = false,
    public val isWholeWord: Boolean = true,
    public val isActive: Boolean = true,
    public val createdBy: String,
    public val updatedBy: String? = null,
    public val createdAt: Instant,
    public val updatedAt: Instant,
    public val startsAt: Instant? = null,
    public val expiresAt: Instant? = null,
    public val note: String? = null,
)

public enum class MatchType {
    EXACT,
    CONTAINS,
}
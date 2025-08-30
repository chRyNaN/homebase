package codes.chriskeenan.home.client.app.shared.feature.users.data.model

import kotlinx.datetime.Instant

public data class UserHandleBlockRule public constructor(
    public val id: String,
    public val phrase: String,
    public val matchType: MatchType = MatchType.EXACT,
    public val isCaseSensitive: Boolean = false,
    public val isWholeWord: Boolean = true,
    public val isActive: Boolean = true,
    public val createdBy: String,
    public val createdAt: Instant,
    public val updatedAt: Instant,
    public val expiresAt: Instant? = null,
    public val note: String? = null,
)

public enum class MatchType {
    EXACT,
    CONTAINS,
}
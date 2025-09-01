package codes.chriskeenan.home.server.backend.feature.users.data.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
@Serializable
public data class UserHandleBlockRuleDto public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "phrase") public val phrase: String,
    @SerialName(value = "match_type") public val matchType: MatchTypeDto = MatchTypeDto.EXACT,
    @SerialName(value = "case_sensitive") public val isCaseSensitive: Boolean = false,
    @SerialName(value = "whole_word") public val isWholeWord: Boolean = true,
    @SerialName(value = "active") public val isActive: Boolean = true,
    @SerialName(value = "created_by") public val createdBy: String,
    @SerialName(value = "updated_by") public val updatedBy: String? = null,
    @SerialName(value = "created_at") public val createdAt: Instant,
    @SerialName(value = "updated_at") public val updatedAt: Instant,
    @SerialName(value = "starts_at") public val startsAt: Instant? = null,
    @SerialName(value = "expires_at") public val expiresAt: Instant? = null,
    @SerialName(value = "note") public val note: String? = null,
)

@Serializable
public enum class MatchTypeDto {
    @SerialName(value = "exact")
    EXACT,

    @SerialName(value = "contains")
    CONTAINS,
}
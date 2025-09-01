package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkUserHandleBlockRule public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "phrase") public val phrase: String,
    @SerialName(value = "match_type") public val matchType: NetworkMatchType = NetworkMatchType.EXACT,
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
public enum class NetworkMatchType {
    @SerialName(value = "exact")
    EXACT,

    @SerialName(value = "contains")
    CONTAINS,
}
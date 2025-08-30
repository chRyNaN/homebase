package codes.chriskeenan.home.server.backend.feature.users.data.api.model

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class HomeMembershipDto public constructor(
    @SerialName(value = "type") public val type: HomeMembershipTypeDto = HomeMembershipTypeDto.MEMBER,
    @SerialName(value = "residency") public val residency: ResidencyStatusDto = ResidencyStatusDto.UNKNOWN,
    // For temporary or requester types
    @SerialName(value = "starts_at") public val startsAt: Instant? = null,
    @SerialName(value = "ends_at") public val endsAt: Instant? = null,
    @SerialName(value = "access_state") public val accessState: HomeAccessStateDto = HomeAccessStateDto.ACTIVE,
    @SerialName(value = "note") public val note: String? = null
)

@Serializable
public enum class HomeMembershipTypeDto {
    @SerialName("member")
    MEMBER,

    @SerialName("temporary")
    TEMPORARY,

    @Deprecated("Moved to distinct model.")
    @SerialName("requester")
    REQUESTER,

    @SerialName("service")
    SERVICE,
}

@Serializable
public enum class HomeAccessStateDto {
    @SerialName("active")
    ACTIVE,

    @SerialName("suspended")
    SUSPENDED,

    @SerialName("revoked")
    REVOKED,

    @SerialName("pending_invitation")
    PENDING_INVITATION,

    @SerialName("pending_approval")
    PENDING_APPROVAL,

    @SerialName("expired")
    EXPIRED,
}
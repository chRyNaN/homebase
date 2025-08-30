package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkHomeMembership public constructor(
    @SerialName(value = "type") public val type: NetworkHomeMembershipType = NetworkHomeMembershipType.MEMBER,
    @SerialName(value = "residency") public val residency: NetworkResidencyStatus = NetworkResidencyStatus.UNKNOWN,
    // For temporary or requester types
    @SerialName(value = "starts_at") public val startsAt: Instant? = null,
    @SerialName(value = "ends_at") public val endsAt: Instant? = null,
    @SerialName(value = "access_state") public val accessState: NetworkHomeAccessState = NetworkHomeAccessState.ACTIVE,
    @SerialName(value = "note") public val note: String? = null
)

@Serializable
public enum class NetworkHomeMembershipType {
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
public enum class NetworkHomeAccessState {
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
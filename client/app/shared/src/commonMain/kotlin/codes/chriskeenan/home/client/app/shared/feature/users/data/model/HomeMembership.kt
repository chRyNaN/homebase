package codes.chriskeenan.home.client.app.shared.feature.users.data.model

import kotlinx.datetime.Instant

public data class HomeMembership public constructor(
    public val type: HomeMembershipType = HomeMembershipType.MEMBER,
    public val residency: ResidencyStatus = ResidencyStatus.UNKNOWN,
    // For temporary or requester types
    public val startsAt: Instant? = null,
    public val endsAt: Instant? = null,
    public val accessState: HomeAccessState = HomeAccessState.ACTIVE,
    public val note: String? = null
)

public enum class HomeMembershipType {
    MEMBER,
    TEMPORARY,

    @Deprecated("Moved to new model")
    REQUESTER,
    SERVICE,
}

public enum class HomeAccessState {
    ACTIVE,
    SUSPENDED,
    REVOKED,

    @Deprecated("Moved to new model")
    PENDING_INVITATION,

    @Deprecated("Moved to new model")
    PENDING_APPROVAL,
    EXPIRED,
}
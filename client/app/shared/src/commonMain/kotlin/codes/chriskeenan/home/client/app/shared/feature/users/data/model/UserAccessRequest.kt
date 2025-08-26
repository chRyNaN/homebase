package codes.chriskeenan.home.client.app.shared.feature.users.data.model

import kotlinx.datetime.Instant

public data class UserAccessRequest public constructor(
    public val id: String,
    public val email: String? = null,
    public val phoneNumber: String? = null,
    public val requestedUsername: String? = null,
    public val requestedDisplayName: String? = null,
    public val requestedMembershipType: HomeMembershipType = HomeMembershipType.MEMBER,
    public val status: UserAccessRequestStatus = UserAccessRequestStatus.PENDING,
    public val reason: String? = null,
    public val createdAt: Instant? = null,
    public val decidedAt: Instant? = null,
    public val decidedByUserId: String? = null,
    public val decisionNote: String? = null,
)

public enum class UserAccessRequestStatus {
    PENDING,
    APPROVED,
    DENIED,
    CANCELLED,
    EXPIRED,
}
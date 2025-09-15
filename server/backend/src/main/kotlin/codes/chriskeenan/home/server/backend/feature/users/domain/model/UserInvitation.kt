package codes.chriskeenan.home.server.backend.feature.users.domain.model

import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
public data class UserInvitation public constructor(
    public val id: String,
    public val email: String? = null,
    public val phoneNumber: String? = null,
    public val invitedByUserId: String,
    public val roles: List<UserRole> = listOf(UserRole.MEMBER),
    public val permissions: List<UserPermission> = emptyList(),
    public val membershipType: HomeMembershipType? = null,
    public val status: UserInvitationStatus = UserInvitationStatus.PENDING,
    public val createdAt: Instant,
    public val updatedAt: Instant,
    public val expiresAt: Instant? = null,
    public val decidedAt: Instant? = null,
    public val lastSentAt: Instant? = null,
    public val attemptCount: Int = 0,
    public val message: String? = null,
)

public enum class UserInvitationStatus {
    PENDING,
    ACCEPTED,
    DECLINED,
    CANCELLED,
    EXPIRED
}
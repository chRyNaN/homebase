package codes.chriskeenan.home.client.app.shared.feature.users.data.network.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserInvitation
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserInvitationStatus
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUserInvitation
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUserInvitationStatus

public fun NetworkUserInvitation.toUserInvitation(): UserInvitation = UserInvitation(
    id = this.id,
    email = this.email,
    phoneNumber = this.phoneNumber,
    invitedByUserId = this.invitedByUserId,
    roles = this.roles.map { it.toUserRole() },
    permissions = this.permissions.map { it.toUserPermission() },
    membershipType = this.membershipType?.toHomeMembershipType(),
    status = this.status.toUserInvitationStatus(),
    createdAt = this.createdAt,
    updatedAt = this.updatedAt,
    expiresAt = this.expiresAt,
    decidedAt = this.decidedAt,
    lastSentAt = this.lastSentAt,
    attemptCount = this.attemptCount,
    message = this.message
)

public fun NetworkUserInvitationStatus.toUserInvitationStatus(): UserInvitationStatus =
    when (this) {
        NetworkUserInvitationStatus.PENDING -> UserInvitationStatus.PENDING
        NetworkUserInvitationStatus.ACCEPTED -> UserInvitationStatus.ACCEPTED
        NetworkUserInvitationStatus.DECLINED -> UserInvitationStatus.DECLINED
        NetworkUserInvitationStatus.CANCELLED -> UserInvitationStatus.CANCELLED
        NetworkUserInvitationStatus.EXPIRED -> UserInvitationStatus.EXPIRED
    }
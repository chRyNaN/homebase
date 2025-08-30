package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserInvitationDto
import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserInvitationStatusDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserInvitation
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserInvitationStatus
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
public fun UserInvitationDto.toUserInvitation(): UserInvitation = UserInvitation(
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

public fun UserInvitationStatusDto.toUserInvitationStatus(): UserInvitationStatus =
    when (this) {
        UserInvitationStatusDto.PENDING -> UserInvitationStatus.PENDING
        UserInvitationStatusDto.ACCEPTED -> UserInvitationStatus.ACCEPTED
        UserInvitationStatusDto.DECLINED -> UserInvitationStatus.DECLINED
        UserInvitationStatusDto.CANCELLED -> UserInvitationStatus.CANCELLED
        UserInvitationStatusDto.EXPIRED -> UserInvitationStatus.EXPIRED
    }
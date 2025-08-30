package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserAccessRequestDto
import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserAccessRequestStatusDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserAccessRequest
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserAccessRequestStatus

public fun UserAccessRequestDto.toUserAccessRequest(): UserAccessRequest = UserAccessRequest(
    id = this.id,
    email = this.email,
    phoneNumber = this.phoneNumber,
    requestedUsername = this.requestedUsername,
    requestedDisplayName = this.requestedDisplayName,
    requestedMembershipType = this.requestedMembershipType.toHomeMembershipType(),
    status = this.status.toUserAccessRequestStatus(),
    reason = this.reason,
    createdAt = this.createdAt,
    decidedAt = this.decidedAt,
    decidedByUserId = this.decidedByUserId,
    decisionNote = this.decisionNote
)

public fun UserAccessRequestStatusDto.toUserAccessRequestStatus(): UserAccessRequestStatus =
    when (this) {
        UserAccessRequestStatusDto.PENDING -> UserAccessRequestStatus.PENDING
        UserAccessRequestStatusDto.APPROVED -> UserAccessRequestStatus.APPROVED
        UserAccessRequestStatusDto.DENIED -> UserAccessRequestStatus.DENIED
        UserAccessRequestStatusDto.CANCELLED -> UserAccessRequestStatus.CANCELLED
        UserAccessRequestStatusDto.EXPIRED -> UserAccessRequestStatus.EXPIRED
    }
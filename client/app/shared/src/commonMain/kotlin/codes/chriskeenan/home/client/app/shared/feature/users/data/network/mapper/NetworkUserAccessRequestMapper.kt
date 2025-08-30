package codes.chriskeenan.home.client.app.shared.feature.users.data.network.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserAccessRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserAccessRequestStatus
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUserAccessRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUserAccessRequestStatus

public fun NetworkUserAccessRequest.toUserAccessRequest(): UserAccessRequest = UserAccessRequest(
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

public fun NetworkUserAccessRequestStatus.toUserAccessRequestStatus(): UserAccessRequestStatus =
    when (this) {
        NetworkUserAccessRequestStatus.PENDING -> UserAccessRequestStatus.PENDING
        NetworkUserAccessRequestStatus.APPROVED -> UserAccessRequestStatus.APPROVED
        NetworkUserAccessRequestStatus.DENIED -> UserAccessRequestStatus.DENIED
        NetworkUserAccessRequestStatus.CANCELLED -> UserAccessRequestStatus.CANCELLED
        NetworkUserAccessRequestStatus.EXPIRED -> UserAccessRequestStatus.EXPIRED
    }
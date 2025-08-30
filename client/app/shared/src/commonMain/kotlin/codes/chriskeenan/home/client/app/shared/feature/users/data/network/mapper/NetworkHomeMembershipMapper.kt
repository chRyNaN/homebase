package codes.chriskeenan.home.client.app.shared.feature.users.data.network.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.HomeAccessState
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.HomeMembership
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.HomeMembershipType
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.ResidencyStatus
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkHomeAccessState
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkHomeMembership
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkHomeMembershipType
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkResidencyStatus

public fun NetworkHomeMembership.toHomeMembership(): HomeMembership = HomeMembership(
    type = this.type.toHomeMembershipType(),
    residency = this.residency.toResidencyStatus(),
    startsAt = this.startsAt,
    endsAt = this.endsAt,
    accessState = this.accessState.toAccessState(),
    note = this.note
)

public fun NetworkHomeMembershipType.toHomeMembershipType(): HomeMembershipType =
    when (this) {
        NetworkHomeMembershipType.MEMBER -> HomeMembershipType.MEMBER
        NetworkHomeMembershipType.TEMPORARY -> HomeMembershipType.TEMPORARY
        NetworkHomeMembershipType.REQUESTER -> HomeMembershipType.REQUESTER
        NetworkHomeMembershipType.SERVICE -> HomeMembershipType.SERVICE
    }

public fun NetworkHomeAccessState.toAccessState(): HomeAccessState =
    when (this) {
        NetworkHomeAccessState.ACTIVE -> HomeAccessState.ACTIVE
        NetworkHomeAccessState.SUSPENDED -> HomeAccessState.SUSPENDED
        NetworkHomeAccessState.REVOKED -> HomeAccessState.REVOKED
        NetworkHomeAccessState.PENDING_INVITATION -> HomeAccessState.PENDING_INVITATION
        NetworkHomeAccessState.PENDING_APPROVAL -> HomeAccessState.PENDING_APPROVAL
        NetworkHomeAccessState.EXPIRED -> HomeAccessState.EXPIRED
    }

public fun NetworkResidencyStatus.toResidencyStatus(): ResidencyStatus =
    when (this) {
        NetworkResidencyStatus.RESIDENT -> ResidencyStatus.RESIDENT
        NetworkResidencyStatus.NON_RESIDENT -> ResidencyStatus.NON_RESIDENT
        NetworkResidencyStatus.UNKNOWN -> ResidencyStatus.UNKNOWN
    }
package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.HomeAccessStateDto
import codes.chriskeenan.home.server.backend.feature.users.data.api.model.HomeMembershipDto
import codes.chriskeenan.home.server.backend.feature.users.data.api.model.HomeMembershipTypeDto
import codes.chriskeenan.home.server.backend.feature.users.data.api.model.ResidencyStatusDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.HomeAccessState
import codes.chriskeenan.home.server.backend.feature.users.data.model.HomeMembership
import codes.chriskeenan.home.server.backend.feature.users.data.model.HomeMembershipType
import codes.chriskeenan.home.server.backend.feature.users.data.model.ResidencyStatus

public fun HomeMembershipDto.toHomeMembership(): HomeMembership = HomeMembership(
    type = this.type.toHomeMembershipType(),
    residency = this.residency.toResidencyStatus(),
    startsAt = this.startsAt,
    endsAt = this.endsAt,
    accessState = this.accessState.toAccessState(),
    note = this.note
)

public fun HomeMembership.toHomeMembershipDto(): HomeMembershipDto = HomeMembershipDto(
    type = this.type.toHomeMembershipTypeDto(),
    residency = this.residency.toResidencyStatusDto(),
    startsAt = this.startsAt,
    endsAt = this.endsAt,
    accessState = this.accessState.toHomeAccessStateDto(),
    note = this.note
)

public fun HomeMembershipTypeDto.toHomeMembershipType(): HomeMembershipType =
    when (this) {
        HomeMembershipTypeDto.MEMBER -> HomeMembershipType.MEMBER
        HomeMembershipTypeDto.TEMPORARY -> HomeMembershipType.TEMPORARY
        HomeMembershipTypeDto.REQUESTER -> HomeMembershipType.REQUESTER
        HomeMembershipTypeDto.SERVICE -> HomeMembershipType.SERVICE
    }

public fun HomeMembershipType.toHomeMembershipTypeDto(): HomeMembershipTypeDto =
    when (this) {
        HomeMembershipType.MEMBER -> HomeMembershipTypeDto.MEMBER
        HomeMembershipType.TEMPORARY -> HomeMembershipTypeDto.TEMPORARY
        HomeMembershipType.REQUESTER -> HomeMembershipTypeDto.REQUESTER
        HomeMembershipType.SERVICE -> HomeMembershipTypeDto.SERVICE
    }

public fun HomeAccessStateDto.toAccessState(): HomeAccessState =
    when (this) {
        HomeAccessStateDto.ACTIVE -> HomeAccessState.ACTIVE
        HomeAccessStateDto.SUSPENDED -> HomeAccessState.SUSPENDED
        HomeAccessStateDto.REVOKED -> HomeAccessState.REVOKED
        HomeAccessStateDto.PENDING_INVITATION -> HomeAccessState.PENDING_INVITATION
        HomeAccessStateDto.PENDING_APPROVAL -> HomeAccessState.PENDING_APPROVAL
        HomeAccessStateDto.EXPIRED -> HomeAccessState.EXPIRED
    }

public fun HomeAccessState.toHomeAccessStateDto(): HomeAccessStateDto =
    when (this) {
        HomeAccessState.ACTIVE -> HomeAccessStateDto.ACTIVE
        HomeAccessState.SUSPENDED -> HomeAccessStateDto.SUSPENDED
        HomeAccessState.REVOKED -> HomeAccessStateDto.REVOKED
        HomeAccessState.PENDING_INVITATION -> HomeAccessStateDto.PENDING_INVITATION
        HomeAccessState.PENDING_APPROVAL -> HomeAccessStateDto.PENDING_APPROVAL
        HomeAccessState.EXPIRED -> HomeAccessStateDto.EXPIRED
    }

public fun ResidencyStatusDto.toResidencyStatus(): ResidencyStatus =
    when (this) {
        ResidencyStatusDto.RESIDENT -> ResidencyStatus.RESIDENT
        ResidencyStatusDto.NON_RESIDENT -> ResidencyStatus.NON_RESIDENT
        ResidencyStatusDto.UNKNOWN -> ResidencyStatus.UNKNOWN
    }

public fun ResidencyStatus.toResidencyStatusDto(): ResidencyStatusDto =
    when (this) {
        ResidencyStatus.RESIDENT -> ResidencyStatusDto.RESIDENT
        ResidencyStatus.NON_RESIDENT -> ResidencyStatusDto.NON_RESIDENT
        ResidencyStatus.UNKNOWN -> ResidencyStatusDto.UNKNOWN
    }
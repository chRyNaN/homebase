package codes.chriskeenan.home.server.backend.feature.users.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.api.mapper.toAccessState
import codes.chriskeenan.home.server.backend.feature.users.api.mapper.toHomeAccessStateDto
import codes.chriskeenan.home.server.backend.feature.users.api.mapper.toHomeMembershipType
import codes.chriskeenan.home.server.backend.feature.users.api.mapper.toHomeMembershipTypeDto
import codes.chriskeenan.home.server.backend.feature.users.api.mapper.toResidencyStatus
import codes.chriskeenan.home.server.backend.feature.users.api.mapper.toResidencyStatusDto
import codes.chriskeenan.home.server.backend.feature.users.api.model.HomeAccessStateDto
import codes.chriskeenan.home.server.backend.feature.users.api.model.HomeMembershipDto
import codes.chriskeenan.home.server.backend.feature.users.api.model.HomeMembershipTypeDto
import codes.chriskeenan.home.server.backend.feature.users.api.model.ResidencyStatusDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.HomeAccessState
import codes.chriskeenan.home.server.backend.feature.users.data.model.HomeMembership
import codes.chriskeenan.home.server.backend.feature.users.data.model.HomeMembershipType
import codes.chriskeenan.home.server.backend.feature.users.data.model.ResidencyStatus

public fun codes.chriskeenan.home.server.backend.feature.users.api.model.HomeMembershipDto.toHomeMembership(): HomeMembership = HomeMembership(
    type = this.type.toHomeMembershipType(),
    residency = this.residency.toResidencyStatus(),
    startsAt = this.startsAt,
    endsAt = this.endsAt,
    accessState = this.accessState.toAccessState(),
    note = this.note
)

public fun HomeMembership.toHomeMembershipDto(): codes.chriskeenan.home.server.backend.feature.users.api.model.HomeMembershipDto =
    _root_ide_package_.codes.chriskeenan.home.server.backend.feature.users.api.model.HomeMembershipDto(
        type = this.type.toHomeMembershipTypeDto(),
        residency = this.residency.toResidencyStatusDto(),
        startsAt = this.startsAt,
        endsAt = this.endsAt,
        accessState = this.accessState.toHomeAccessStateDto(),
        note = this.note
    )

public fun codes.chriskeenan.home.server.backend.feature.users.api.model.HomeMembershipTypeDto.toHomeMembershipType(): HomeMembershipType =
    when (this) {
        _root_ide_package_.codes.chriskeenan.home.server.backend.feature.users.api.model.HomeMembershipTypeDto.MEMBER -> HomeMembershipType.MEMBER
        _root_ide_package_.codes.chriskeenan.home.server.backend.feature.users.api.model.HomeMembershipTypeDto.TEMPORARY -> HomeMembershipType.TEMPORARY
        _root_ide_package_.codes.chriskeenan.home.server.backend.feature.users.api.model.HomeMembershipTypeDto.REQUESTER -> HomeMembershipType.REQUESTER
        _root_ide_package_.codes.chriskeenan.home.server.backend.feature.users.api.model.HomeMembershipTypeDto.SERVICE -> HomeMembershipType.SERVICE
    }

public fun HomeMembershipType.toHomeMembershipTypeDto(): codes.chriskeenan.home.server.backend.feature.users.api.model.HomeMembershipTypeDto =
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
package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserRoleDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserRole

public fun UserRoleDto.toUserRole(): UserRole = when (this) {
    UserRoleDto.OWNER -> UserRole.OWNER
    UserRoleDto.ADMIN -> UserRole.ADMIN
    UserRoleDto.MEMBER -> UserRole.MEMBER
    UserRoleDto.VIEWER -> UserRole.VIEWER
    UserRoleDto.GUEST -> UserRole.GUEST
    UserRoleDto.SERVICE -> UserRole.SERVICE
}

public fun UserRole.toUserRoleDto(): UserRoleDto = when (this) {
    UserRole.OWNER -> UserRoleDto.OWNER
    UserRole.ADMIN -> UserRoleDto.ADMIN
    UserRole.MEMBER -> UserRoleDto.MEMBER
    UserRole.VIEWER -> UserRoleDto.VIEWER
    UserRole.GUEST -> UserRoleDto.GUEST
    UserRole.SERVICE -> UserRoleDto.SERVICE
}
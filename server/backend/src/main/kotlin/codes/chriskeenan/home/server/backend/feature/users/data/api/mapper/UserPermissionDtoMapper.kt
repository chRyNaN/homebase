package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserPermissionDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserPermission

public fun UserPermissionDto.toUserPermission(): UserPermission = UserPermission(
    value = this.value
)

public fun UserPermission.toUserPermissionDto(): UserPermissionDto = UserPermissionDto(
    value = this.value
)
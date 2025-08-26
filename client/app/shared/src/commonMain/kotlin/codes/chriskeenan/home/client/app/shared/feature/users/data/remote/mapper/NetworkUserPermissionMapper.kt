package codes.chriskeenan.home.client.app.shared.feature.users.data.remote.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserPermission
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserPermission

public fun NetworkUserPermission.toUserPermission(): UserPermission = UserPermission(
    value = this.value
)

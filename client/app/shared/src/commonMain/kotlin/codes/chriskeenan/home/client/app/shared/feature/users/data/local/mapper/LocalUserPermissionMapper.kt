package codes.chriskeenan.home.client.app.shared.feature.users.data.local.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserPermission

public fun String.toUserPermission(): UserPermission = UserPermission(this)

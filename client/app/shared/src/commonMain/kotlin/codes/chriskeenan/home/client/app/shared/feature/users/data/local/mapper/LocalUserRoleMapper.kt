package codes.chriskeenan.home.client.app.shared.feature.users.data.local.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserRole

public fun String.toUserRole(): UserRole = when (this) {
    "OWNER" -> UserRole.OWNER
    "ADMIN" -> UserRole.ADMIN
    "MEMBER" -> UserRole.MEMBER
    "VIEWER" -> UserRole.VIEWER
    "GUEST" -> UserRole.GUEST
    "SERVICE" -> UserRole.SERVICE
    else -> UserRole.MEMBER
}

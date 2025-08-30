package codes.chriskeenan.home.client.app.shared.feature.users.data.network.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserRole
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUserRole

public fun NetworkUserRole.toUserRole(): UserRole = when (this) {
    NetworkUserRole.OWNER -> UserRole.OWNER
    NetworkUserRole.ADMIN -> UserRole.ADMIN
    NetworkUserRole.MEMBER -> UserRole.MEMBER
    NetworkUserRole.VIEWER -> UserRole.VIEWER
    NetworkUserRole.GUEST -> UserRole.GUEST
    NetworkUserRole.SERVICE -> UserRole.SERVICE
}

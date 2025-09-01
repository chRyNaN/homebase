package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserDetailsDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserDetails

public fun UserDetailsDto.toUserDetails(): UserDetails = UserDetails(
    user = this.user.toUser(),
    profile = this.profile.toUserProfile(),
    status = this.status?.toUserStatus(),
    importantEvents = this.importantEvents.map { it.toUserImportantEvent() },
)
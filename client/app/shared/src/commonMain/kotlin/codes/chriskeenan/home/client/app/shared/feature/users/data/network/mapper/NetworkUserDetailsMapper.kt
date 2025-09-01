package codes.chriskeenan.home.client.app.shared.feature.users.data.network.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserDetails
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUserDetails

public fun NetworkUserDetails.toUserDetails(): UserDetails = UserDetails(
    user = this.user.toUser(),
    profile = this.profile.toUserProfile(),
    status = this.status?.toUserStatus(),
    importantEvents = this.importantEvents.map { it.toUserImportantEvent() },
)
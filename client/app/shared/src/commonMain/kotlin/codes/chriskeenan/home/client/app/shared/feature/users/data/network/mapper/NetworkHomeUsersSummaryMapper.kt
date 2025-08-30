package codes.chriskeenan.home.client.app.shared.feature.users.data.network.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.HomeUsersSummary
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkHomeUsersSummary

public fun NetworkHomeUsersSummary.toHomeUsersSummary(): HomeUsersSummary = HomeUsersSummary(
    totalUsers = this.totalUsers,
    activeMembers = this.activeMembers,
    temporaryUsers = this.temporaryUsers,
    admins = this.admins,
    pendingRequests = this.pendingRequests,
    presentNow = this.presentNow,
    homeUserIds = this.homeUserIds
)
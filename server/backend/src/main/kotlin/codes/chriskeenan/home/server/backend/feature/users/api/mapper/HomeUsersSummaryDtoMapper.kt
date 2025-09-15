package codes.chriskeenan.home.server.backend.feature.users.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.HomeUsersSummaryDto
import codes.chriskeenan.home.server.backend.feature.users.domain.model.HomeUsersSummary

public fun HomeUsersSummaryDto.toHomeUsersSummary(): HomeUsersSummary = HomeUsersSummary(
    totalUsers = this.totalUsers,
    activeMembers = this.activeMembers,
    temporaryUsers = this.temporaryUsers,
    admins = this.admins,
    pendingRequests = this.pendingRequests,
    presentNow = this.presentNow,
    homeUserIds = this.homeUserIds
)
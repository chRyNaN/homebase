package codes.chriskeenan.home.client.app.shared.feature.users.data.network.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserImportantEvent
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserImportantEventVisibilityLevel
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUserImportantEvent
import codes.chriskeenan.home.client.app.shared.feature.users.data.network.model.NetworkUserImportantEventVisibilityLevel

public fun NetworkUserImportantEvent.toUserImportantEvent(): UserImportantEvent = UserImportantEvent(
    eventId = this.eventId,
    label = this.label,
    date = this.date,
    note = this.note,
    visibilityLevel = this.visibilityLevel.toUserImportantEventVisibilityLevel()
)

public fun NetworkUserImportantEventVisibilityLevel.toUserImportantEventVisibilityLevel(): UserImportantEventVisibilityLevel =
    when (this) {
        NetworkUserImportantEventVisibilityLevel.PUBLIC -> UserImportantEventVisibilityLevel.PUBLIC
        NetworkUserImportantEventVisibilityLevel.HOME -> UserImportantEventVisibilityLevel.HOME
        NetworkUserImportantEventVisibilityLevel.ADMINS -> UserImportantEventVisibilityLevel.ADMINS
        NetworkUserImportantEventVisibilityLevel.PRIVATE -> UserImportantEventVisibilityLevel.PRIVATE
    }
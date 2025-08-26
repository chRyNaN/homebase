package codes.chriskeenan.home.client.app.shared.feature.users.data.local.mapper

import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserImportantEvent
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserImportantEventVisibilityLevel
import kotlinx.datetime.LocalDate
import users.codes.chriskeenan.home.client.app.shared.feature.users.data.local.db.User_important_event

public fun User_important_event.toUserImportantEvent(): UserImportantEvent = UserImportantEvent(
    eventId = this.event_id,
    label = this.label,
    date = LocalDate.parse(this.date),
    note = this.note,
    visibilityLevel = when (this.visibility_level) {
        "PUBLIC" -> UserImportantEventVisibilityLevel.PUBLIC
        "HOME" -> UserImportantEventVisibilityLevel.HOME
        "ADMINS" -> UserImportantEventVisibilityLevel.ADMINS
        "PRIVATE" -> UserImportantEventVisibilityLevel.PRIVATE
        else -> UserImportantEventVisibilityLevel.HOME
    }
)

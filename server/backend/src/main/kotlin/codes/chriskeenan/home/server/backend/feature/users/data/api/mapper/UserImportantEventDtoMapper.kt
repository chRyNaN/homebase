package codes.chriskeenan.home.server.backend.feature.users.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserImportantEventDto
import codes.chriskeenan.home.server.backend.feature.users.data.api.model.UserImportantEventVisibilityLevelDto
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserImportantEvent
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserImportantEventVisibilityLevel

public fun UserImportantEventDto.toUserImportantEvent(): UserImportantEvent = UserImportantEvent(
    eventId = this.eventId,
    label = this.label,
    date = this.date,
    note = this.note,
    visibilityLevel = this.visibilityLevel.toUserImportantEventVisibilityLevel()
)

public fun UserImportantEvent.toUserImportantEventDto(): UserImportantEventDto = UserImportantEventDto(
    eventId = this.eventId,
    label = this.label,
    date = this.date,
    note = this.note,
    visibilityLevel = this.visibilityLevel.toUserImportantEventVisibilityLevelDto()
)

public fun UserImportantEventVisibilityLevelDto.toUserImportantEventVisibilityLevel(): UserImportantEventVisibilityLevel =
    when (this) {
        UserImportantEventVisibilityLevelDto.PUBLIC -> UserImportantEventVisibilityLevel.PUBLIC
        UserImportantEventVisibilityLevelDto.HOME -> UserImportantEventVisibilityLevel.HOME
        UserImportantEventVisibilityLevelDto.ADMINS -> UserImportantEventVisibilityLevel.ADMINS
        UserImportantEventVisibilityLevelDto.PRIVATE -> UserImportantEventVisibilityLevel.PRIVATE
    }

public fun UserImportantEventVisibilityLevel.toUserImportantEventVisibilityLevelDto(): UserImportantEventVisibilityLevelDto =
    when (this) {
        UserImportantEventVisibilityLevel.PUBLIC -> UserImportantEventVisibilityLevelDto.PUBLIC
        UserImportantEventVisibilityLevel.HOME -> UserImportantEventVisibilityLevelDto.HOME
        UserImportantEventVisibilityLevel.ADMINS -> UserImportantEventVisibilityLevelDto.ADMINS
        UserImportantEventVisibilityLevel.PRIVATE -> UserImportantEventVisibilityLevelDto.PRIVATE
    }
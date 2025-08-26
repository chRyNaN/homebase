package codes.chriskeenan.home.client.app.shared.feature.users.data.model

import kotlinx.datetime.LocalDate

public data class UserImportantEvent public constructor(
    public val eventId: String,
    public val label: String,
    public val date: LocalDate,
    public val note: String? = null,
    public val visibilityLevel: UserImportantEventVisibilityLevel = UserImportantEventVisibilityLevel.HOME,
)

public enum class UserImportantEventVisibilityLevel {
    PUBLIC,
    HOME,
    ADMINS,
    PRIVATE
}
package codes.chriskeenan.home.client.app.shared.feature.users.data.model

public data class UserDetails public constructor(
    public val user: User,
    public val profile: UserProfile,
    public val status: UserStatus? = null,
    public val importantEvents: List<UserImportantEvent> = emptyList(),
)
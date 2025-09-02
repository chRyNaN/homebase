package codes.chriskeenan.home.client.app.shared.feature.users.data.model

public data class UserRelationship public constructor(
    public val toId: String,
    public val value: String,
    public val details: String? = null,
    public val visibilityLevel: UserRelationshipVisibilityLevel = UserRelationshipVisibilityLevel.HOME,
)

public enum class UserRelationshipVisibilityLevel {
    PUBLIC,
    HOME,
    ADMINS,
    PRIVATE
}
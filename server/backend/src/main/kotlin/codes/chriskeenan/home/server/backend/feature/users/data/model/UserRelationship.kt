package codes.chriskeenan.home.server.backend.feature.users.data.model

public data class UserRelationship public constructor(
    public val toId: String,
    public val value: String,
    public val details: String? = null
)
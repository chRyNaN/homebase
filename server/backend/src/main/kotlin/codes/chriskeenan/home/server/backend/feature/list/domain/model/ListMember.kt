package codes.chriskeenan.home.server.backend.feature.list.domain.model

public data class ListMember public constructor(
    public val userId: String,
    public val role: ListMemberRole = ListMemberRole.EDITOR
)
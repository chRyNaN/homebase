package codes.chriskeenan.home.client.app.shared.feature.list.data.model

public data class ListMember public constructor(
    public val userId: String,
    public val role: ListMemberRole = ListMemberRole.EDITOR
)
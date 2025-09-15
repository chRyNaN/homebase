package codes.chriskeenan.home.server.backend.feature.users.domain.model

public data class HomeUsersSummary public constructor(
    public val totalUsers: Int,
    public val activeMembers: Int,
    public val temporaryUsers: Int,
    public val admins: Int,
    public val pendingRequests: Int,
    public val presentNow: Int,
    public val homeUserIds: List<String> = emptyList()
)
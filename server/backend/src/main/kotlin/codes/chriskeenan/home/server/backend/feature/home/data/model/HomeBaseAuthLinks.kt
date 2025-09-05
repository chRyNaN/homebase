package codes.chriskeenan.home.server.backend.feature.home.data.model

public sealed class HomeBaseAuthLinks

public data class HomeBaseOAuthLinks public constructor(
    public val configurationUri: String,
    public val authUri: String,
) : HomeBaseAuthLinks()
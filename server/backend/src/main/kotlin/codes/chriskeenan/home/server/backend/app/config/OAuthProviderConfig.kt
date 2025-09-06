package codes.chriskeenan.home.server.backend.app.config

public data class OAuthProviderConfig public constructor(
    public val baseUrl: String,
    public val authUrl: String,
    public val introspectionUrl: String,
)
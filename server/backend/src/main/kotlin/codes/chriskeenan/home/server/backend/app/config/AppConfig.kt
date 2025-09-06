package codes.chriskeenan.home.server.backend.app.config

public data class AppConfig public constructor(
    public val database: DatabaseConfig,
    public val server: ServerConfig,
    public val oauthProvider: OAuthProviderConfig,
) {

    public fun interface Loader {
        public fun load(): AppConfig
    }
}
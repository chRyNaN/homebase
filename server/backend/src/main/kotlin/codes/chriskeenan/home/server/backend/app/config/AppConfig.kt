package codes.chriskeenan.home.server.backend.app.config

import codes.chriskeenan.home.server.backend.app.config.feature.FeaturesConfig

public data class AppConfig public constructor(
    public val database: DatabaseConfig,
    public val server: ServerConfig,
    public val client: ClientConfig? = null,
    public val features: FeaturesConfig,
) {

    public fun interface Loader {
        public fun load(): AppConfig
    }
}
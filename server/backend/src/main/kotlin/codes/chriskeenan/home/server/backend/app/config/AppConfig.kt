package codes.chriskeenan.home.server.backend.app.config

import codes.chriskeenan.home.server.backend.app.config.feature.FeaturesConfig
import codes.chriskeenan.home.server.backend.app.config.smtp.SmtpConfig

public data class AppConfig public constructor(
    public val database: DatabaseConfig,
    public val server: ServerConfig,
    public val client: ClientConfig? = null,
    public val features: FeaturesConfig,
    public val smtp: SmtpConfig? = null,
) {

    public fun interface Loader {
        public fun load(): AppConfig
    }
}
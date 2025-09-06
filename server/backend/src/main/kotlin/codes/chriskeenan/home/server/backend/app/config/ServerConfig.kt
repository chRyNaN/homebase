package codes.chriskeenan.home.server.backend.app.config

public data class ServerConfig public constructor(
    public val port: Int = 8080,
    public val host: String = "localhost"
)
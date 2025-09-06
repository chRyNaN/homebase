package codes.chriskeenan.home.server.backend.app.config

import com.sksamuel.hoplite.Masked

public data class DatabaseConfig public constructor(
    public val username: String,
    public val password: Masked? = null,
    public val host: String = "localhost",
    public val port: Int = 5432,
)
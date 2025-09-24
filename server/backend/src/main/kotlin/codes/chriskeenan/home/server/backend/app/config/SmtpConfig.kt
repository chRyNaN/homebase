package codes.chriskeenan.home.server.backend.app.config

public data class SmtpConfig public constructor(
    public val host: String,
    public val port: Int = 587, // 587 (STARTTLS) or 465 (SSL)
    public val username: String? = null,
    public val password: String? = null,

    // Security
    public val useStartTLS: Boolean = true,
    public val useSSL: Boolean = false,

    // Timeouts (ms)
    public val connectionTimeoutMs: Int = 10_000,
    public val readTimeoutMs: Int = 10_000,
    public val writeTimeoutMs: Int = 10_000,

    // Defaults
    public val fromAddress: String,
    public val fromName: String? = null,

    // Optional OAuth2 (if using XOAUTH2)
    public val oauth2AccessToken: String? = null,
)
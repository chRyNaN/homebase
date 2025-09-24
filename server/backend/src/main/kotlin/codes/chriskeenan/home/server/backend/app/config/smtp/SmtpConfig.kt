package codes.chriskeenan.home.server.backend.app.config.smtp

import org.simplejavamail.api.email.config.DkimConfig
import org.simplejavamail.api.email.config.SmimeEncryptionConfig
import org.simplejavamail.api.email.config.SmimeSigningConfig
import org.simplejavamail.api.mailer.config.TransportStrategy

public data class SmtpConfig public constructor(
    public val host: String,
    public val port: Int = 587,
    public val username: String? = null,
    public val password: String? = null,
    public val connectionTimeoutMs: Int = 10_000,
    public val readTimeoutMs: Int = 10_000,
    public val writeTimeoutMs: Int = 10_000,
    public val fromAddress: String? = null,
    public val fromName: String? = null,
    public val oauth2AccessToken: String? = null,
    public val strategy: TransportStrategy = TransportStrategy.SMTPS,
    public val dkimConfig: DkimConfig? = null,
    public val sMimeSigningConfig: SmimeSigningConfig? = null,
    public val sMimeEncryptionConfig: SmimeEncryptionConfig? = null,
)
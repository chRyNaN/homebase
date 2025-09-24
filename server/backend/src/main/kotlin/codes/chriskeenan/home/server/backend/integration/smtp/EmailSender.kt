package codes.chriskeenan.home.server.backend.integration.smtp

import codes.chriskeenan.home.server.backend.app.config.smtp.SmtpConfig
import org.simplejavamail.api.email.config.DkimConfig
import org.simplejavamail.api.email.config.SmimeEncryptionConfig
import org.simplejavamail.api.email.config.SmimeSigningConfig
import org.simplejavamail.api.mailer.config.TransportStrategy

public fun interface EmailSender {

    public suspend fun send(email: Email)

    public companion object
}

public suspend fun EmailSender.send(
    builder: EmailBuilder.() -> Unit
) {
    val emailBuilder = DefaultEmailBuilder()

    builder.invoke(emailBuilder)

    this.send(email = emailBuilder.build())
}

public val EmailSender.Companion.NoOp: EmailSender
    get() = noOpEmailSender

private val noOpEmailSender = EmailSender {}

public fun EmailSender.Companion.from(
    config: SmtpConfig
): EmailSender = JvmEmailSender(config = config)

@Suppress("NOTHING_TO_INLINE")
public inline fun EmailSender.Companion.from(
    username: String,
    password: String,
    port: Int,
    host: String,
    strategy: TransportStrategy = TransportStrategy.SMTPS,
    dkimConfig: DkimConfig? = null,
    sMimeSigningConfig: SmimeSigningConfig? = null,
    sMimeEncryptionConfig: SmimeEncryptionConfig? = null
): EmailSender = EmailSender.from(
    config = SmtpConfig(
        username = username,
        password = password,
        port = port,
        host = host,
        strategy = strategy,
        dkimConfig = dkimConfig,
        sMimeSigningConfig = sMimeSigningConfig,
        sMimeEncryptionConfig = sMimeEncryptionConfig
    )
)

private class JvmEmailSender(
    private val config: SmtpConfig
) : EmailSender {

    private val mailer = config.toMailer()

    override suspend fun send(email: Email) {
        val jvmEmail = email.toJvmEmail(config = config)

        mailer.sendEmail(jvmEmail)
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is JvmEmailSender) return false

        if (config != other.config) return false

        return mailer == other.mailer
    }

    override fun hashCode(): Int {
        var result = config.hashCode()
        result = 31 * result + mailer.hashCode()
        return result
    }

    override fun toString(): String =
        "JvmEmailSender(config=$config, mailer=$mailer)"
}
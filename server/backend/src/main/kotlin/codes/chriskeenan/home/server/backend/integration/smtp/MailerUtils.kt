package codes.chriskeenan.home.server.backend.integration.smtp

import codes.chriskeenan.home.server.backend.app.config.smtp.SmtpConfig
import kotlinx.coroutines.future.await
import org.simplejavamail.api.email.Email
import org.simplejavamail.api.mailer.Mailer
import org.simplejavamail.mailer.MailerBuilder

/**
 * Converts this [SmtpConfig] instance into a [Mailer] that can be used for sending emails.
 */
public fun SmtpConfig.toMailer(): Mailer =
    MailerBuilder.withSMTPServerUsername(this.username)
        .withSMTPServerPassword(this.password)
        .withSMTPServerPort(this.port)
        .withSMTPServerHost(this.host)
        .withTransportStrategy(this.strategy)
        .buildMailer()

/**
 * Sends the provided [email] message using the [Mailer]. This is a convenience function to
 * invoking the [Mailer.sendMail] and awaiting the result using a suspending function.
 */
public suspend inline fun Mailer.sendEmail(email: Email) {
    this.sendMail(email).await()
}
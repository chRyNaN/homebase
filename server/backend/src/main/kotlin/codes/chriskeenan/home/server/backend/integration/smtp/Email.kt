package codes.chriskeenan.home.server.backend.integration.smtp

import codes.chriskeenan.home.server.backend.app.config.smtp.SmtpConfig
import org.simplejavamail.api.email.CalendarMethod
import org.simplejavamail.api.email.Recipient

public data class Email public constructor(
    public val subject: String? = null,
    public val from: Recipient? = null,
    public val to: List<Recipient>,
    public val cc: List<Recipient> = emptyList(),
    public val bcc: List<Recipient> = emptyList(),
    public val bounceTo: Recipient? = null,
    public val plainText: String? = null,
    public val htmlText: String? = null,
    public val calendarText: String? = null,
    public val calendarMethod: CalendarMethod = CalendarMethod.ADD
) {

    public companion object
}

internal fun Email.toJvmEmail(config: SmtpConfig): org.simplejavamail.api.email.Email {
    val builder = org.simplejavamail.email.EmailBuilder.startingBlank()

    val from = this.from ?: config.fromAddress?.let { address -> Recipient(config.fromName, address, null) }

    builder.withSubject(this.subject)

    if (from != null) {
        builder.from(from)
    }

    builder.to(this.to)
        .cc(this.cc)
        .bcc(this.bcc)
        .withBounceTo(this.bounceTo)
        .withPlainText(this.plainText)
        .withHTMLText(htmlText)

    this.calendarText?.let { calendarText ->
        builder.withCalendarText(this.calendarMethod, calendarText)
    }

    if (config.dkimConfig != null) {
        builder.signWithDomainKey(config.dkimConfig)
    }

    if (config.sMimeSigningConfig != null) {
        builder.signWithSmime(config.sMimeSigningConfig)
    }

    if (config.sMimeEncryptionConfig != null) {
        builder.encryptWithSmime(config.sMimeEncryptionConfig)
    }

    return builder.buildEmail()
}
package codes.chriskeenan.home.server.backend.integration.smtp

import kotlinx.html.HTML
import kotlinx.html.html
import kotlinx.html.stream.appendHTML
import org.simplejavamail.api.email.CalendarMethod
import org.simplejavamail.api.email.Recipient

public interface EmailBuilder {

    public fun subject(value: String?)

    public fun from(value: Recipient?)

    public fun to(vararg recipients: Recipient)

    public fun cc(vararg recipients: Recipient)

    public fun bcc(vararg recipients: Recipient)

    public fun bounceTo(recipient: Recipient)

    public fun plainText(value: String)

    public fun htmlText(builder: HTML.() -> Unit)

    public fun calendarText(method: CalendarMethod, value: String)

    public companion object
}

public operator fun Email.Companion.invoke(
    builder: EmailBuilder.() -> Unit
): Email {
    val emailBuilder = DefaultEmailBuilder()

    builder.invoke(emailBuilder)

    return emailBuilder.build()
}

internal class DefaultEmailBuilder internal constructor(
    private var subject: String? = null,
    private var from: Recipient? = null,
    to: List<Recipient> = emptyList(),
    cc: List<Recipient> = emptyList(),
    bcc: List<Recipient> = emptyList(),
    private var bounceTo: Recipient? = null,
    private var plainText: String? = null,
    private var htmlText: String? = null,
    private var calendarText: String? = null,
    private var calendarMethod: CalendarMethod = CalendarMethod.ADD
) : EmailBuilder {

    private val to = mutableListOf<Recipient>().apply {
        addAll(to)
    }
    private val cc = mutableListOf<Recipient>().apply {
        addAll(cc)
    }
    private val bcc = mutableListOf<Recipient>().apply {
        addAll(bcc)
    }

    override fun subject(value: String?) {
        this.subject = value
    }

    override fun from(value: Recipient?) {
        this.from = value
    }

    override fun to(vararg recipients: Recipient) {
        this.to.clear()
        this.to.addAll(recipients)
    }

    override fun cc(vararg recipients: Recipient) {
        this.cc.clear()
        this.cc.addAll(recipients)
    }

    override fun bcc(vararg recipients: Recipient) {
        this.bcc.clear()
        this.bcc.addAll(recipients)
    }

    override fun bounceTo(recipient: Recipient) {
        this.bounceTo = recipient
    }

    override fun plainText(value: String) {
        this.plainText = value
    }

    override fun htmlText(builder: HTML.() -> Unit) {
        val sb = StringBuilder()

        sb.appendHTML(
            prettyPrint = false,
            xhtmlCompatible = true
        ).html {
            builder.invoke(this)
        }

        this.htmlText = sb.toString()
    }

    override fun calendarText(method: CalendarMethod, value: String) {
        this.calendarMethod = method
        this.calendarText = value
    }

    internal fun build(): Email =
        Email(
            subject = subject,
            from = from,
            to = to.toList(),
            cc = cc.toList(),
            bcc = bcc.toList(),
            bounceTo = bounceTo,
            plainText = plainText,
            htmlText = htmlText,
            calendarText = calendarText,
            calendarMethod = calendarMethod
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is DefaultEmailBuilder) return false

        if (subject != other.subject) return false
        if (from != other.from) return false
        if (to != other.to) return false
        if (cc != other.cc) return false
        if (bcc != other.bcc) return false
        if (bounceTo != other.bounceTo) return false
        if (plainText != other.plainText) return false
        if (htmlText != other.htmlText) return false
        if (calendarText != other.calendarText) return false

        return calendarMethod == other.calendarMethod
    }

    override fun hashCode(): Int {
        var result = subject?.hashCode() ?: 0
        result = 31 * result + (from?.hashCode() ?: 0)
        result = 31 * result + to.hashCode()
        result = 31 * result + cc.hashCode()
        result = 31 * result + bcc.hashCode()
        result = 31 * result + (bounceTo?.hashCode() ?: 0)
        result = 31 * result + (plainText?.hashCode() ?: 0)
        result = 31 * result + (htmlText?.hashCode() ?: 0)
        result = 31 * result + (calendarText?.hashCode() ?: 0)
        result = 31 * result + calendarMethod.hashCode()
        return result
    }

    override fun toString(): String =
        "DefaultEmailBuilder(subject=$subject, from=$from, to=$to, cc=$cc, bcc=$bcc, bounceTo=$bounceTo, plainText=$plainText, htmlText=$htmlText, calendarText=$calendarText, calendarMethod=$calendarMethod)"
}
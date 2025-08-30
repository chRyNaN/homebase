package codes.chriskeenan.home.server.backend.util

public enum class Severity {
    Debug,
    Info,
    Verbose,
    Warning,
    Error,
    Fatal;
}

public fun interface Logger {

    public fun log(
        severity: Severity,
        tag: String?,
        message: String?,
        cause: Throwable?,
    )

    public companion object
}

public inline fun Logger.debug(
    cause: Throwable? = null,
    tag: String? = null,
    crossinline message: () -> Any?
) {
    this.log(
        severity = Severity.Debug,
        cause = cause,
        tag = tag,
        message = message.invoke()?.toString(),
    )
}

public inline fun Logger.info(
    cause: Throwable? = null,
    tag: String? = null,
    crossinline message: () -> Any?
) {
    this.log(
        severity = Severity.Info,
        cause = cause,
        tag = tag,
        message = message.invoke()?.toString(),
    )
}

public inline fun Logger.verbose(
    cause: Throwable? = null,
    tag: String? = null,
    crossinline message: () -> Any?
) {
    this.log(
        severity = Severity.Verbose,
        cause = cause,
        tag = tag,
        message = message.invoke()?.toString(),
    )
}

public inline fun Logger.warning(
    cause: Throwable? = null,
    tag: String? = null,
    crossinline message: () -> Any?
) {
    this.log(
        severity = Severity.Warning,
        cause = cause,
        tag = tag,
        message = message.invoke()?.toString(),
    )
}

public inline fun Logger.error(
    cause: Throwable? = null,
    tag: String? = null,
    crossinline message: () -> Any?
) {
    this.log(
        severity = Severity.Error,
        cause = cause,
        tag = tag,
        message = message.invoke()?.toString(),
    )
}

public inline fun Logger.fatal(
    cause: Throwable? = null,
    tag: String? = null,
    crossinline message: () -> Any?
) {
    this.log(
        severity = Severity.Fatal,
        cause = cause,
        tag = tag,
        message = message.invoke()?.toString(),
    )
}

@Suppress("NOTHING_TO_INLINE")
public inline fun Logger.debug(message: String, cause: Throwable? = null, tag: String? = null) {
    this.log(
        severity = Severity.Debug,
        cause = cause,
        tag = tag,
        message = message,
    )
}

@Suppress("NOTHING_TO_INLINE")
public inline fun Logger.info(message: String, cause: Throwable? = null, tag: String? = null) {
    this.log(
        severity = Severity.Info,
        cause = cause,
        tag = tag,
        message = message,
    )
}

@Suppress("NOTHING_TO_INLINE")
public inline fun Logger.verbose(message: String, cause: Throwable? = null, tag: String? = null) {
    this.log(
        severity = Severity.Verbose,
        cause = cause,
        tag = tag,
        message = message,
    )
}

@Suppress("NOTHING_TO_INLINE")
public inline fun Logger.warning(message: String, cause: Throwable? = null, tag: String? = null) {
    this.log(
        severity = Severity.Warning,
        cause = cause,
        tag = tag,
        message = message,
    )
}

@Suppress("NOTHING_TO_INLINE")
public inline fun Logger.error(message: String, cause: Throwable? = null, tag: String? = null) {
    this.log(
        severity = Severity.Error,
        cause = cause,
        tag = tag,
        message = message,
    )
}

@Suppress("NOTHING_TO_INLINE")
public inline fun Logger.fatal(message: String, cause: Throwable? = null, tag: String? = null) {
    this.log(
        severity = Severity.Fatal,
        cause = cause,
        tag = tag,
        message = message,
    )
}

internal class KtorLogger internal constructor(
    private val logger: io.ktor.util.logging.Logger
) : Logger {

    override fun log(
        severity: Severity,
        tag: String?,
        message: String?,
        cause: Throwable?,
    ) {
        val fullMessage = buildString {
            tag?.let { tag -> append("$tag: ") }

            message?.let { message -> append(message) }

            cause?.message?.let { causeMessage ->
                if (message != null) {
                    append(": ")
                    append(causeMessage)
                } else {
                    append(causeMessage)
                }
            }
        }

        when (severity) {
            Severity.Info -> logger.info(fullMessage, cause)
            Severity.Debug -> logger.debug(fullMessage, cause)
            Severity.Verbose -> logger.trace(fullMessage, cause)
            Severity.Warning -> logger.warn(fullMessage, cause)
            Severity.Error -> logger.error(fullMessage, cause)
            Severity.Fatal -> logger.error(fullMessage, cause)
        }
    }
}

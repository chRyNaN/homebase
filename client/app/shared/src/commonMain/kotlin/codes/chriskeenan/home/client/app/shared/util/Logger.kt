package codes.chriskeenan.home.client.app.shared.util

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

    public companion object : Logger by PlatformLogger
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

internal expect val PlatformLogger: Logger
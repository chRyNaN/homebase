package codes.chriskeenan.home.server.backend.util

import codes.chriskeenan.home.shared.port.telemetry.Logger
import codes.chriskeenan.home.shared.port.telemetry.Severity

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
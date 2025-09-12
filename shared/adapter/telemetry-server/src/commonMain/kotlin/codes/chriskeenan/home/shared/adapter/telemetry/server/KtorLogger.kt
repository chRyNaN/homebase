package codes.chriskeenan.home.shared.adapter.telemetry.server

import codes.chriskeenan.home.shared.port.telemetry.Severity
import io.ktor.util.logging.Logger

internal class KtorLogger internal constructor(
    private val logger: Logger
) : codes.chriskeenan.home.shared.port.telemetry.Logger {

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
            Severity.Info -> if (cause != null) {
                logger.info(fullMessage, cause)
            } else {
                logger.info(fullMessage)
            }

            Severity.Debug -> if (cause != null) {
                logger.debug(fullMessage, cause)
            } else {
                logger.debug(fullMessage)
            }

            Severity.Verbose -> if (cause != null) {
                logger.trace(fullMessage, cause)
            } else {
                logger.trace(fullMessage)
            }

            Severity.Warning -> if (cause != null) {
                logger.warn(fullMessage, cause)
            } else {
                logger.warn(fullMessage)
            }

            Severity.Error -> if (cause != null) {
                logger.error(fullMessage, cause)
            } else {
                logger.error(fullMessage)
            }

            Severity.Fatal -> if (cause != null) {
                logger.error(fullMessage, cause)
            } else {
                logger.error(fullMessage)
            }
        }
    }
}
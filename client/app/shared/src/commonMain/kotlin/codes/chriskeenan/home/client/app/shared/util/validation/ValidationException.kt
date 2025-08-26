package codes.chriskeenan.home.client.app.shared.util.validation

/**
 * Represents a validation exception.
 */
public open class ValidationException public constructor(
    message: String? = null,
    cause: Throwable? = null
) : RuntimeException(
    message,
    cause
)
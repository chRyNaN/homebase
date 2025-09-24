package codes.chriskeenan.home.server.backend.feature.authentication.domain.validator

import codes.chriskeenan.home.shared.port.validation.Validator
import me.tatarka.inject.annotations.Inject

internal class EmailValidator @Inject internal constructor() : Validator<String, String> {

    override fun validate(value: String): Result<String> {
        val formatted = value.trim().lowercase()

        if (formatted.isBlank()) return Result.failure(IllegalArgumentException("Email cannot be blank."))

        val validator = org.apache.commons.validator.routines.EmailValidator.getInstance(true, true)

        return if (validator.isValid(formatted)) {
            Result.success(formatted)
        } else {
            Result.failure(IllegalArgumentException("Invalid email address: '$value'."))
        }
    }
}
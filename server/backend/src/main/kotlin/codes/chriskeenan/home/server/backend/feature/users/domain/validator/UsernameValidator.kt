package codes.chriskeenan.home.server.backend.feature.users.domain.validator

import codes.chriskeenan.home.shared.port.validation.Validator
import me.tatarka.inject.annotations.Inject

internal class UsernameValidator @Inject internal constructor() : Validator<String, String> {

    private val usernameRegex = Regex("^[a-z][a-z0-9_-]{0,29}$")

    override fun validate(value: String): Result<String> {
        val formatted = value.trim().lowercase()

        if (formatted.isEmpty()) {
            return Result.failure(IllegalArgumentException("Username cannot be empty."))
        }

        if (formatted.length > 30) {
            return Result.failure(IllegalArgumentException("Username cannot exceed 30 characters."))
        }

        return if (!usernameRegex.matches(formatted)) {
            Result.failure(IllegalArgumentException("Invalid username format."))
        } else {
            Result.success(formatted)
        }
    }
}
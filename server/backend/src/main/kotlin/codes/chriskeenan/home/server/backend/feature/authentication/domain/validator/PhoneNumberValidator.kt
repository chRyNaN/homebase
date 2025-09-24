package codes.chriskeenan.home.server.backend.feature.authentication.domain.validator

import codes.chriskeenan.home.shared.port.validation.Validator
import com.google.i18n.phonenumbers.PhoneNumberUtil
import me.tatarka.inject.annotations.Inject

internal class PhoneNumberValidator @Inject internal constructor() : Validator<String, String> {

    override fun validate(value: String): Result<String> {
        val formatted = value.trim()

        if (formatted.isBlank()) return Result.failure(IllegalArgumentException("Phone number cannot be blank."))

        val util = PhoneNumberUtil.getInstance()
        val number = util.parse(formatted, "US")
        val isValid = util.isValidNumber(number)

        return if (isValid) {
            val e164 = util.format(number, PhoneNumberUtil.PhoneNumberFormat.E164)

            Result.success(e164)
        } else {
            Result.failure(IllegalArgumentException("Invalid phone number: '$value'."))
        }
    }
}
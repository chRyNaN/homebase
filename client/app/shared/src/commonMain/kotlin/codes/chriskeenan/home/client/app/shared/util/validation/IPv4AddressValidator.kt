package codes.chriskeenan.home.client.app.shared.util.validation

/**
 * Determines whether a [String] is in a valid IPv4 Address format.
 */
internal object IPv4AddressValidator : Validator<String?, String> {

    private const val IP_ADDRESS = ("((25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9])\\.(25[0-5]|2[0-4]"
            + "[0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1]"
            + "[0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}"
            + "|[1-9][0-9]|[0-9]))")
    private val IP_ADDRESS_REGEX = Regex(IP_ADDRESS)

    override fun validate(value: String?): Result<String> {
        if (value == null) {
            return Result.failure(IllegalArgumentException("Value cannot be null"))
        }

        if (!value.matches(IP_ADDRESS_REGEX)) {
            return Result.failure(IllegalArgumentException("Invalid IPv4 address: $value"))
        }

        return Result.success(value)
    }
}
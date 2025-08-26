package codes.chriskeenan.home.client.app.shared.util.validation

/**
 * Determines whether a [String] is in a valid IPv6 Address format.
 */
internal object IPv6AddressValidator : Validator<String?, String> {

    /**
     * Regex for an IPv6 Address.
     *
     * Note that this value is adapted from the following StackOverflow answer:
     * https://stackoverflow.com/a/17871737/1478764
     */
    private const val IPV6_ADDRESS =
        ("(([0-9a-fA-F]{1,4}:){7,7}[0-9a-fA-F]{1,4}|([0-9a-fA-F]{1,4}:){1,7}:|([0-9a-fA-F]{1,4}:){1,6}:[0-9a-fA-F]{1,4}"
                + "|([0-9a-fA-F]{1,4}:){1,5}(:[0-9a-fA-F]{1,4}){1,2}|([0-9a-fA-F]{1,4}:){1,4}(:[0-9a-fA-F]{1,4}){1,3}|"
                + "([0-9a-fA-F]{1,4}:){1,3}(:[0-9a-fA-F]{1,4}){1,4}|([0-9a-fA-F]{1,4}:){1,2}(:[0-9a-fA-F]{1,4}){1,5}|"
                + "[0-9a-fA-F]{1,4}:((:[0-9a-fA-F]{1,4}){1,6})|:((:[0-9a-fA-F]{1,4}){1,7}|:)|fe80:(:[0-9a-fA-F]{0,4})"
                + "{0,4}%[0-9a-zA-Z]{1,}|::(ffff(:0{1,4}){0,1}:){0,1}((25[0-5]|(2[0-4]|1{0,1}[0-9]){0,1}[0-9])\\.)"
                + "{3,3}(25[0-5]|(2[0-4]|1{0,1}[0-9]){0,1}[0-9])|([0-9a-fA-F]{1,4}:){1,4}:((25[0-5]|(2[0-4]|1{0,1}"
                + "[0-9]){0,1}[0-9])\\.){3,3}(25[0-5]|(2[0-4]|1{0,1}[0-9]){0,1}[0-9]))")
    private val IPV6_ADDRESS_REGEX = Regex(IPV6_ADDRESS)

    override fun validate(value: String?): Result<String> {
        if (value == null) {
            return Result.failure(IllegalArgumentException("Value cannot be null"))
        }

        if (!value.matches(IPV6_ADDRESS_REGEX)) {
            return Result.failure(IllegalArgumentException("Invalid IPv6 address: $value"))
        }

        return Result.success(value)
    }
}
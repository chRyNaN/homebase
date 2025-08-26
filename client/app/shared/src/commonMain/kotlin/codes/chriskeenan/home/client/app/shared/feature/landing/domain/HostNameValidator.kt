package codes.chriskeenan.home.client.app.shared.feature.landing.domain

import codes.chriskeenan.home.client.app.shared.util.Uri
import codes.chriskeenan.home.client.app.shared.util.validation.IPv4AddressValidator
import codes.chriskeenan.home.client.app.shared.util.validation.IPv6AddressValidator
import codes.chriskeenan.home.client.app.shared.util.validation.Validator
import codes.chriskeenan.home.client.app.shared.util.validation.isValid

internal object HostNameValidator : Validator<String, String> {

    override fun validate(value: String): Result<String> {
        val text = value.trim()
        if (text.isEmpty()) {
            return Result.failure(IllegalArgumentException("Host name cannot be empty"))
        }

        val uri = Uri.parseOrNull(text)

        if (uri != null && uri.scheme != null) {
            return Result.success(text)
        }

        if (isValidFqdn(text)) {
            return Result.success(text)
        }

        if (IPv4AddressValidator.isValid(text)) {
            return Result.success(text)
        }

        if (IPv6AddressValidator.isValid(text)) {
            return Result.success(text)
        }

        return Result.failure(IllegalArgumentException("Invalid host name: $text"))
    }

    /**
     * Validates a Fully Qualified Domain Name (FQDN).
     *
     * Rules:
     * - Optional trailing dot allowed when [allowTrailingDot] = true (default).
     * - Must contain at least one dot (i.e., have a TLD).
     * - Total length (without trailing dot) must be <= 253 characters.
     * - Each label: 1..63 chars, only [A-Za-z0-9-], no leading/trailing hyphen.
     * - TLD: at least 2 letters (A-Z), or "xn--" punycode if [allowPunycode] = true.
     */
    private fun isValidFqdn(
        input: String,
        allowTrailingDot: Boolean = true,
        allowPunycode: Boolean = true
    ): Boolean {
        var host = input.trim()
        if (host.isEmpty()) return false

        // Handle optional trailing dot for absolute FQDNs.
        if (host.last() == '.') {
            if (!allowTrailingDot) return false
            host = host.dropLast(1)
            if (host.isEmpty()) return false
        }

        // Overall length per RFC is 253 (labels + dots), excluding trailing dot.
        if (host.length > 253) return false

        // Must have at least one dot to enforce TLD presence.
        if (!host.contains('.')) return false

        val labels = host.split('.')
        // Disallow empty labels (leading/trailing dot or consecutive dots).
        if (labels.any { it.isEmpty() }) return false

        // Validate each label.
        for (label in labels) {
            if (label.length !in 1..63) return false
            if (label.first() == '-' || label.last() == '-') return false
            if (!label.all { it.isLetterOrDigit() || it == '-' }) return false
        }

        // Validate TLD (last label).
        val tld = labels.last()
        val tldOk = when {
            allowPunycode && tld.length >= 4 && tld.startsWith("xn--", ignoreCase = true) -> {
                // Basic shape check: punycode must be alnum-hyphen after prefix and overall label rules already ensured.
                val rest = tld.substring(4)
                rest.isNotEmpty() && rest.all { it.isLetterOrDigit() || it == '-' }
            }

            else -> tld.length >= 2 && tld.all { it.isLetter() }
        }

        return tldOk
    }
}
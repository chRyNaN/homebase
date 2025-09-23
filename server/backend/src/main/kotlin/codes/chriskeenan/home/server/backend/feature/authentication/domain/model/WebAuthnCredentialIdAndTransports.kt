package codes.chriskeenan.home.server.backend.feature.authentication.domain.model

public data class WebAuthnCredentialIdAndTransports public constructor(
    public val credentialId: ByteArray,
    public val transports: Set<String> = emptySet(),
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is WebAuthnCredentialIdAndTransports) return false

        if (!credentialId.contentEquals(other.credentialId)) return false

        return transports == other.transports
    }

    override fun hashCode(): Int {
        var result = credentialId.contentHashCode()
        result = 31 * result + transports.hashCode()
        return result
    }
}
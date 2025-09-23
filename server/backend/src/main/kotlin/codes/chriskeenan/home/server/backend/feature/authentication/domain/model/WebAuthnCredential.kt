package codes.chriskeenan.home.server.backend.feature.authentication.domain.model

import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
public data class WebAuthnCredential public constructor(
    public val id: String,
    public val rpId: String? = null,
    public val credentialId: ByteArray,
    public val userId: String,
    public val publicKey: ByteArray,
    public val signatureCount: Long,
    public val createdAt: Instant,
    public val updatedAt: Instant,
    public val lastUsedAt: Instant? = null,
    public val aaguid: String? = null,
    public val transports: List<String> = emptyList(),
    public val displayName: String? = null,
    public val backupEligible: Boolean? = null,
    public val backupState: Boolean? = null,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is WebAuthnCredential) return false

        if (signatureCount != other.signatureCount) return false
        if (backupEligible != other.backupEligible) return false
        if (backupState != other.backupState) return false
        if (id != other.id) return false
        if (rpId != other.rpId) return false
        if (!credentialId.contentEquals(other.credentialId)) return false
        if (userId != other.userId) return false
        if (!publicKey.contentEquals(other.publicKey)) return false
        if (aaguid != other.aaguid) return false
        if (transports != other.transports) return false
        if (displayName != other.displayName) return false
        if (createdAt != other.createdAt) return false
        if (updatedAt != other.updatedAt) return false

        return lastUsedAt == other.lastUsedAt
    }

    override fun hashCode(): Int {
        var result = signatureCount.hashCode()
        result = 31 * result + (backupEligible?.hashCode() ?: 0)
        result = 31 * result + (backupState?.hashCode() ?: 0)
        result = 31 * result + id.hashCode()
        result = 31 * result + (rpId?.hashCode() ?: 0)
        result = 31 * result + credentialId.contentHashCode()
        result = 31 * result + userId.hashCode()
        result = 31 * result + publicKey.contentHashCode()
        result = 31 * result + (aaguid?.hashCode() ?: 0)
        result = 31 * result + transports.hashCode()
        result = 31 * result + (displayName?.hashCode() ?: 0)
        result = 31 * result + createdAt.hashCode()
        result = 31 * result + updatedAt.hashCode()
        result = 31 * result + (lastUsedAt?.hashCode() ?: 0)
        return result
    }
}
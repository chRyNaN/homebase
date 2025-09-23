package codes.chriskeenan.home.server.backend.feature.authentication.domain.model

import kotlin.time.ExperimentalTime
import kotlin.time.Instant

/**
 * Represents an account identifier associated with a user. This can include email, phone numbers,
 * usernames, or any other identifier types, along with their properties and metadata.
 *
 * @property id A unique identifier for the account identifier entry in the system.
 * @property userId The ID of the user to whom the account identifier belongs.
 * @property type The type of account identifier, such as EMAIL, PHONE, or USERNAME.
 * @property value The canonical or normalized form of the account identifier (e.g., lowercased email or
 * E.164 formatted phone number), used for lookups and comparisons.
 * @property displayValue An optional user-friendly representation of the identifier (e.g., formatted phone
 * number or email address).
 * @property verificationStatus Indicates the current verification status of the account identifier
 * (e.g., UNVERIFIED, PENDING, VERIFIED).
 * @property verifiedAt The timestamp when the account identifier was successfully verified, if applicable.
 * @property revokedAt The timestamp when the account identifier was revoked, if applicable.
 * @property verificationExpiresAt The timestamp when the verification validity for this identifier expires.
 * @property lastChallengeAt The timestamp of the last verification challenge issued for this identifier.
 * @property verificationMethod The method used to verify the identifier, such as EMAIL_LINK or SMS_OTP,
 * if applicable.
 * @property isPrimary Indicates if this account identifier is marked as the primary one for the user.
 * @property createdAt The timestamp when the account identifier entry was created.
 * @property updatedAt The timestamp when the account identifier entry was last updated.
 * @property lastUsedAt The timestamp when this account identifier was last actively utilized, if applicable.
 * @property name An optional name or label for the identifier, such as "Work email" or "Mobile phone".
 * @property metadata A map containing free-form metadata associated with the account identifier, stored
 * as JSON in the system.
 */
@OptIn(ExperimentalTime::class)
public data class AccountIdentifier public constructor(
    public val id: String,
    public val userId: String,
    public val type: AccountIdentifierType,

    // Canonical/normalized lookup value (e.g., lowercased email, E.164 phone)
    public val value: String,

    // Optional UI-friendly form
    public val displayValue: String? = null,

    // Verification state
    public val verificationStatus: AccountVerificationStatus = AccountVerificationStatus.UNVERIFIED,
    public val verifiedAt: Instant? = null,
    public val revokedAt: Instant? = null,
    public val verificationExpiresAt: Instant? = null,
    public val lastChallengeAt: Instant? = null,

    // If you keep method as TEXT in DB, you can map it to this enum or keep as raw String
    public val verificationMethod: AccountVerificationMethod? = null,

    // Primary flag (maps from is_primary = TRUE in DB)
    public val isPrimary: Boolean = false,

    // Lifecycle
    public val createdAt: Instant,
    public val updatedAt: Instant,
    public val lastUsedAt: Instant? = null,

    // Optional name/label shown to users (e.g., "Work email")
    public val name: String? = null,

    // Free-form metadata (JSON stored as TEXT in DB)
    public val metadata: Map<String, Any>? = null
)
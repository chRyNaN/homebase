package codes.chriskeenan.home.server.backend.feature.push.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class PushRegistrationResponseBodyDto public constructor(
    @SerialName(value = "type") public val type: PushRegistrationType,
    @SerialName(value = "registration_id") public val registrationId: String,
    @SerialName(value = "created_at") public val createdAt: String,
    @SerialName(value = "updated_at") public val updatedAt: String,
    @SerialName(value = "created") public val created: Boolean = false,
    @SerialName(value = "status") public val status: PushRegistrationStatus = PushRegistrationStatus.ACTIVE,
    @SerialName(value = "credential_fingerprint") public val credentialFingerprint: String? = null,
    @SerialName(value = "warnings") public val warnings: List<String> = emptyList(),
)
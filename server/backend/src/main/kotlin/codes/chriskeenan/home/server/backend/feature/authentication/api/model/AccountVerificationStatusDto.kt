package codes.chriskeenan.home.server.backend.feature.authentication.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class AccountVerificationStatus {

    @SerialName(value = "unverified")
    UNVERIFIED,

    @SerialName(value = "pending")
    PENDING,

    @SerialName(value = "verified")
    VERIFIED,

    @SerialName(value = "revoked")
    REVOKED,

    @SerialName(value = "expired")
    EXPIRED
}
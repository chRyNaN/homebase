package codes.chriskeenan.home.server.backend.feature.authentication.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class UserRegistrationChallengeResponseBodyDto public constructor(
    @SerialName(value = "method") public val methodDto: AccountVerificationMethodDto? = null,
)
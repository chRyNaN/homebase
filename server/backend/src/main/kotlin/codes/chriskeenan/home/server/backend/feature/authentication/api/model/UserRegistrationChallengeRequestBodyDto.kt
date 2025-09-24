package codes.chriskeenan.home.server.backend.feature.authentication.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class UserRegistrationChallengeRequestBodyDto public constructor(
    @SerialName(value = "type") public val type: AccountIdentifierTypeDto,
    @SerialName(value = "identifier") public val identifier: String,
    @SerialName(value = "user") public val user: UserRegistrationOptionsDto,
    @SerialName(value = "account") public val account: AccountRegistrationOptionsDto? = null,
)
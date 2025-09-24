package codes.chriskeenan.home.server.backend.feature.authentication.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class AccountRegistrationOptionsDto public constructor(
    @SerialName(value = "name") public val name: String? = null
)
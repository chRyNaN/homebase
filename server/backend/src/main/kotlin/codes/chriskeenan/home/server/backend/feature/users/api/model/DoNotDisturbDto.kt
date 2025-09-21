package codes.chriskeenan.home.server.backend.feature.users.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class DoNotDisturbDto public constructor(
    @SerialName(value = "enabled") public val enabled: Boolean = false,
)
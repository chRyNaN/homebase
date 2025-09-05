package codes.chriskeenan.home.server.backend.feature.home.data.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class HomeBaseFeatureDto public constructor(
    @SerialName(value = "name") public val name: String,
)
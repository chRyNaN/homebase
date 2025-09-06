package codes.chriskeenan.home.server.backend.integration.adguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class RemoveClientRequestBody public constructor(
    @SerialName(value = "name") public val name: String
)
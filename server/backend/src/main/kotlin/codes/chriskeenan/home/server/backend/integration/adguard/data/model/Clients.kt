package codes.chriskeenan.home.server.backend.integration.adguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class Clients public constructor(
    @SerialName(value = "clients") public val clients: List<codes.chriskeenan.home.server.backend.integration.adguard.data.model.Client>? = null,
    @SerialName(value = "auto_clients") public val autoClients: List<codes.chriskeenan.home.server.backend.integration.adguard.data.model.ClientAuto>? = null,
    @SerialName(value = "supported_tags") public val supportedTags: List<String>? = null
)
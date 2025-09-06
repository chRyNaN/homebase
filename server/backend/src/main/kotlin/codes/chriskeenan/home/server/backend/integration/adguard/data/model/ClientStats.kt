package codes.chriskeenan.home.server.backend.integration.adguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class ClientStats public constructor(
    @SerialName(value = "name") public val name: String, // Client IP or ID
    @SerialName(value = "count") public val count: Int // Number of DNS queries from this client
)
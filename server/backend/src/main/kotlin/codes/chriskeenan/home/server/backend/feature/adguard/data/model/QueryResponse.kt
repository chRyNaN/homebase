package codes.chriskeenan.home.server.backend.feature.adguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class QueryLogResponse public constructor(
    @SerialName(value = "oldest") val oldest: String? = null,
    @SerialName(value = "data") public val items: List<QueryLogItem> = emptyList()
)
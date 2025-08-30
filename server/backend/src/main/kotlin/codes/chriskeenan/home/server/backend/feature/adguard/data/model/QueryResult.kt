package codes.chriskeenan.home.server.backend.feature.adguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class QueryResult public constructor(
    @SerialName(value = "is_filtered") public val isFiltered: Boolean, // True if blocked
    @SerialName(value = "reason") public val reason: FilterReason? = null, // Reason for filtering, e.g., "FilteredBlackList"
    @SerialName(value = "filter_id") public val filterId: String? = null
)
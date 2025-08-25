package codes.chriskeenan.home.client.app.shared.feature.search.api.result

import codes.chriskeenan.home.client.app.shared.api.pagination.Cursor
import codes.chriskeenan.home.client.app.shared.api.pagination.Direction
import codes.chriskeenan.home.client.app.shared.api.pagination.PageRequest
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class SearchRequest(
    @SerialName(value = "query") override val data: String,
    @SerialName(value = "direction") override val direction: Direction = Direction.After,
    @SerialName(value = "cursor") override val cursor: Cursor? = null,
    @SerialName(value = "count") override val count: UInt = PageRequest.DEFAULT_COUNT,
    @SerialName(value = "sort") override val sort: SearchRequestSortOptions? = null,
    @SerialName(value = "filters") override val filters: SearchRequestFilters? = null
) : PageRequest<String, SearchRequestSortOptions, SearchRequestFilters>
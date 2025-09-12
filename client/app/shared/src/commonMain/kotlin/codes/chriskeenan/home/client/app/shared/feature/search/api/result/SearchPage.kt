package codes.chriskeenan.home.client.app.shared.feature.search.api.result

import codes.chriskeenan.home.shared.port.storage.pagination.Page
import codes.chriskeenan.home.shared.port.storage.pagination.PageInfo
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class SearchPage(
    @SerialName(value = "results") public val results: List<SearchResult> = emptyList(),
    @SerialName(value = "info") public val info: PageInfo = PageInfo(),
) : Page<SearchResult> {

    override suspend fun get(): List<SearchResult> = results
}
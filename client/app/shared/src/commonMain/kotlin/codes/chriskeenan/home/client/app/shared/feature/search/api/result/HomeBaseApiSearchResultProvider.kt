package codes.chriskeenan.home.client.app.shared.feature.search.api.result

import codes.chriskeenan.home.client.app.shared.feature.search.api.SearchNetworkService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import me.tatarka.inject.annotations.Inject

internal class HomeBaseApiSearchResultProvider @Inject internal constructor(
    private val service: SearchNetworkService
) : SearchResultProvider {

    override fun provide(request: SearchRequest): Flow<SearchPage> = flow {
        emit(service.search(request))
    }
}
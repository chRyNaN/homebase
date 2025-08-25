package codes.chriskeenan.home.client.app.shared.feature.search.api.suggestion

import codes.chriskeenan.home.client.app.shared.feature.search.api.SearchNetworkService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import me.tatarka.inject.annotations.Inject

internal class HomeBaseApiSearchSuggestionProvider @Inject internal constructor(
    private val service: SearchNetworkService
) : SearchSuggestionProvider {

    override fun provide(request: SearchSuggestionRequest): Flow<SearchSuggestionPage> = flow {
        emit(service.suggest(request))
    }
}
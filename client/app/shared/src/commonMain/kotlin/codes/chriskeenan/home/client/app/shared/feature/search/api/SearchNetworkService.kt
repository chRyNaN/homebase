package codes.chriskeenan.home.client.app.shared.feature.search.api

import codes.chriskeenan.home.client.app.shared.feature.search.api.result.SearchPage
import codes.chriskeenan.home.client.app.shared.feature.search.api.result.SearchRequest
import codes.chriskeenan.home.client.app.shared.feature.search.api.suggestion.SearchSuggestionPage
import codes.chriskeenan.home.client.app.shared.feature.search.api.suggestion.SearchSuggestionRequest
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.POST

public interface SearchNetworkService {

    @POST("/search/suggestion")
    public suspend fun suggest(
        @Body request: SearchSuggestionRequest
    ): SearchSuggestionPage

    @POST("/search")
    public suspend fun search(
        @Body request: SearchRequest
    ): SearchPage
}
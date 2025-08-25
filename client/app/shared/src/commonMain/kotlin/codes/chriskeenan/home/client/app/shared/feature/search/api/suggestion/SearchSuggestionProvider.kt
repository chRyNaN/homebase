package codes.chriskeenan.home.client.app.shared.feature.search.api.suggestion

import codes.chriskeenan.home.client.app.shared.feature.search.api.SearchProvider

public interface SearchSuggestionProvider :
    SearchProvider<String, SearchSuggestionRequestSortOptions, SearchSuggestionRequestFilters, SearchSuggestionRequest, SearchSuggestionPage> {

    public companion object
}
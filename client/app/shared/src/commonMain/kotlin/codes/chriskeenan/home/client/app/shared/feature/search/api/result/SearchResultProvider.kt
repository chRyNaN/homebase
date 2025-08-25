package codes.chriskeenan.home.client.app.shared.feature.search.api.result

import codes.chriskeenan.home.client.app.shared.feature.search.api.SearchProvider

public interface SearchResultProvider :
    SearchProvider<String, SearchRequestSortOptions, SearchRequestFilters, SearchRequest, SearchPage> {

    public companion object
}
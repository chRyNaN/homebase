package codes.chriskeenan.home.client.app.shared.feature.search.api

import kotlinx.coroutines.flow.Flow

public interface SearchProviderStateContainer<Result> {

    public val results: Flow<Result>

    public suspend fun query(value: String)

    public suspend fun clear()

    // TODO: hasNextPage(), loadNextPage()

    public companion object
}
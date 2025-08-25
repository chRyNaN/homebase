package codes.chriskeenan.home.client.app.shared.feature.search.api

import kotlinx.coroutines.flow.Flow

public interface SearchProvider<Result> {

    public fun provide(
        query: String,
        page: Int? = null
    ): Flow<Result>

    public companion object
}
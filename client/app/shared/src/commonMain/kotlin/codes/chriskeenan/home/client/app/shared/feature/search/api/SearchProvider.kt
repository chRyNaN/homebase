package codes.chriskeenan.home.client.app.shared.feature.search.api

import codes.chriskeenan.home.client.app.shared.api.pagination.PageRequest
import kotlinx.coroutines.flow.Flow

public interface SearchProvider<Data : Any, Sort : Any, Filter : Any, Request : PageRequest<Data, Sort, Filter>, Result : Any> {

    public fun provide(request: Request): Flow<Result>

    public companion object
}
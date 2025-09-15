package codes.chriskeenan.home.server.backend.feature.users.domain.model

import codes.chriskeenan.home.server.backend.core.data.pagination.SortOrder

public data class SearchUsersSorting public constructor(
    public val sortBy: SearchUsersSortBy = SearchUsersSortBy.RELEVANCE,
    public val order: SortOrder = SortOrder.DESC
)

public enum class SearchUsersSortBy {
    RELEVANCE,
    USERNAME,
    DISPLAY_NAME,
    CREATED_AT,
    UPDATED_AT,
    LAST_SEEN_AT,
    IMPORTANT_EVENT_DAYS_UNTIL
}
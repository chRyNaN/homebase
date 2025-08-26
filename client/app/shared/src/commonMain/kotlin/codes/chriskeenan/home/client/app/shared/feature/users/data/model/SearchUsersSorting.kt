package codes.chriskeenan.home.client.app.shared.feature.users.data.model

import codes.chriskeenan.home.client.app.shared.api.pagination.SortOrder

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
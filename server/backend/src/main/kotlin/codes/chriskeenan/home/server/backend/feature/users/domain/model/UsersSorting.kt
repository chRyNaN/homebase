package codes.chriskeenan.home.server.backend.feature.users.domain.model

import codes.chriskeenan.home.shared.contract.pagination.SortOrder

public data class UsersSorting public constructor(
    public val sortBy: UsersSortBy = UsersSortBy.RELEVANCE,
    public val order: SortOrder = SortOrder.DESC
)

public enum class UsersSortBy {
    RELEVANCE,
    USERNAME,
    DISPLAY_NAME,
    CREATED_AT,
    UPDATED_AT,
    LAST_SEEN_AT,
    IMPORTANT_EVENT_DAYS_UNTIL
}
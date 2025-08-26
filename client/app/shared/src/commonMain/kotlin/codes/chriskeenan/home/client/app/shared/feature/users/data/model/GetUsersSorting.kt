package codes.chriskeenan.home.client.app.shared.feature.users.data.model

import codes.chriskeenan.home.client.app.shared.api.pagination.SortOrder

public data class GetUsersSorting public constructor(
    val sortBy: GetUsersSortBy = GetUsersSortBy.USERNAME,
    val order: SortOrder = SortOrder.DESC,
)

public enum class GetUsersSortBy {
    USERNAME,
    DISPLAY_NAME,
    CREATED_AT,
    UPDATED_AT,
    LAST_SEEN_AT,
    ROLE_PRIORITY,          // define a role ordering server-side
    MEMBERSHIP_TYPE,        // stable enum order
    ACCESS_STATE,           // stable enum order
    PRESENCE_STATE,         // ONLINE > AWAY > OFFLINE, etc.
    IMPORTANT_EVENT_NEXT_DATE,
    IMPORTANT_EVENT_DAYS_UNTIL
}
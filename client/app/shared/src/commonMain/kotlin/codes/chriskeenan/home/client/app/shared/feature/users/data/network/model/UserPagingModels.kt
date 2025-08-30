package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import codes.chriskeenan.home.client.app.shared.api.pagination.Cursor
import codes.chriskeenan.home.client.app.shared.api.pagination.Direction
import codes.chriskeenan.home.client.app.shared.api.pagination.Page
import codes.chriskeenan.home.client.app.shared.api.pagination.PageInfo
import codes.chriskeenan.home.client.app.shared.api.pagination.PageRequest
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Requests for paginated users listing/search
@Serializable
public data class NetworkListUsersRequest(
    @SerialName("direction") val direction: Direction = Direction.After,
    @SerialName("cursor") val cursor: Cursor? = null,
    @SerialName("count") val count: UInt = PageRequest.DEFAULT_COUNT,
    @SerialName("sort") val sort: UsersSortOptions? = null,
    @SerialName("filters") val filters: UsersFilters? = null,
)

@Serializable
public data class NetworkSearchUsersRequest(
    @SerialName("query") val query: String,
    @SerialName("direction") val direction: Direction = Direction.After,
    @SerialName("cursor") val cursor: Cursor? = null,
    @SerialName("count") val count: UInt = PageRequest.DEFAULT_COUNT,
    @SerialName("sort") val sort: UsersSearchSortOptions? = null,
    @SerialName("filters") val filters: UsersSearchFilters? = null,
)

@Serializable
public data class NetworkUsersPage(
    @SerialName("users") val users: List<NetworkUser> = emptyList(),
    @SerialName("info") val info: PageInfo = PageInfo(),
) : Page<NetworkUser> {
    override suspend fun get(): List<NetworkUser> = users
}

// Filters and sorting for users list/search – mirror repository concepts but in network-friendly form
@Serializable
public data class UsersFilters(
    @SerialName("role") val role: NetworkUserRole? = null,
    @SerialName("membership_type") val membershipType: NetworkHomeMembershipType? = null,
    @SerialName("access_state") val accessState: NetworkHomeAccessState? = null,
    @SerialName("present") val present: Boolean? = null,
)

@Serializable
public data class UsersSortOptions(
    @SerialName("sort_by") val sortBy: UsersSortBy = UsersSortBy.USERNAME,
    @SerialName("order") val order: codes.chriskeenan.home.client.app.shared.api.pagination.SortOrder = codes.chriskeenan.home.client.app.shared.api.pagination.SortOrder.DESC,
)

@Serializable
public enum class UsersSortBy {
    @SerialName("username") USERNAME,
    @SerialName("display_name") DISPLAY_NAME,
    @SerialName("created_at") CREATED_AT,
    @SerialName("updated_at") UPDATED_AT,
    @SerialName("last_seen_at") LAST_SEEN_AT,
    @SerialName("role_priority") ROLE_PRIORITY,
    @SerialName("membership_type") MEMBERSHIP_TYPE,
    @SerialName("access_state") ACCESS_STATE,
    @SerialName("presence_state") PRESENCE_STATE,
    @SerialName("important_event_next_date") IMPORTANT_EVENT_NEXT_DATE,
    @SerialName("important_event_days_until") IMPORTANT_EVENT_DAYS_UNTIL,
}

@Serializable
public data class UsersSearchFilters(
    // Expandable for future user search filters; currently empty placeholder
    @SerialName("placeholder") val placeholder: String? = null,
)

@Serializable
public data class UsersSearchSortOptions(
    @SerialName("sort_by") val sortBy: UsersSearchSortBy = UsersSearchSortBy.RELEVANCE,
    @SerialName("order") val order: codes.chriskeenan.home.client.app.shared.api.pagination.SortOrder = codes.chriskeenan.home.client.app.shared.api.pagination.SortOrder.DESC,
)

@Serializable
public enum class UsersSearchSortBy {
    @SerialName("relevance") RELEVANCE,
    @SerialName("username") USERNAME,
    @SerialName("display_name") DISPLAY_NAME,
    @SerialName("created_at") CREATED_AT,
    @SerialName("updated_at") UPDATED_AT,
    @SerialName("last_seen_at") LAST_SEEN_AT,
    @SerialName("important_event_days_until") IMPORTANT_EVENT_DAYS_UNTIL,
}

// Access Requests paging
@Serializable
public data class ListAccessRequestsRequest(
    @SerialName("direction") val direction: Direction = Direction.After,
    @SerialName("cursor") val cursor: Cursor? = null,
    @SerialName("count") val count: UInt = PageRequest.DEFAULT_COUNT,
    @SerialName("status") val status: NetworkUserAccessRequestStatus? = null,
)

@Serializable
public data class AccessRequestsPage(
    @SerialName("requests") val requests: List<NetworkUserAccessRequest> = emptyList(),
    @SerialName("info") val info: PageInfo = PageInfo(),
) : Page<NetworkUserAccessRequest> {
    override suspend fun get(): List<NetworkUserAccessRequest> = requests
}

// Invitations paging and create
@Serializable
public data class ListInvitationsRequest(
    @SerialName("direction") val direction: Direction = Direction.After,
    @SerialName("cursor") val cursor: Cursor? = null,
    @SerialName("count") val count: UInt = PageRequest.DEFAULT_COUNT,
)

@Serializable
public data class InvitationsPage(
    @SerialName("invitations") val invitations: List<NetworkUserInvitation> = emptyList(),
    @SerialName("info") val info: PageInfo = PageInfo(),
) : Page<NetworkUserInvitation> {
    override suspend fun get(): List<NetworkUserInvitation> = invitations
}

@Serializable
public data class CreateInvitationRequest(
    @SerialName("email") val email: String,
)

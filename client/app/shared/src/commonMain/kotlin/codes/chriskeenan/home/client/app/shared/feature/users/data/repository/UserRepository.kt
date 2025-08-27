package codes.chriskeenan.home.client.app.shared.feature.users.data.repository

import app.cash.paging.PagingConfig
import app.cash.paging.PagingData
import codes.chriskeenan.home.client.app.shared.api.LoadingState
import codes.chriskeenan.home.client.app.shared.api.text.RichText
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.GetUsersFilters
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.GetUsersSorting
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.HomeMembershipType
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.HomeUsersSummary
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.SearchUsersFilters
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.SearchUsersSorting
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.User
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserAccessRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserDetails
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserHomePresenceStatus
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserInvitation
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserLink
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserPermission
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserRelationship
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserRole
import kotlinx.coroutines.flow.Flow
import kotlin.time.Instant

public interface UserRepository {

    public fun getHomeUsersSummary(): Flow<HomeUsersSummary>

    public fun getUsers(
        filters: GetUsersFilters? = null,
        sorting: GetUsersSorting? = null,
        config: PagingConfig = PagingConfig(pageSize = 20),
    ): Flow<PagingData<User>>

    public fun searchUsers(
        query: String,
        filters: SearchUsersFilters? = null,
        sorting: SearchUsersSorting? = null,
        config: PagingConfig = PagingConfig(pageSize = 20),
    ): Flow<PagingData<User>>

    public fun getUser(id: String): Flow<User?>

    public fun getUserDetails(id: String): Flow<UserDetails?>

    public suspend fun updateUsername(
        userId: String,
        username: String
    )

    public suspend fun updateDisplayName(
        userId: String,
        displayName: String
    )

    public fun updateAvatarImage(
        userId: String,
        uri: String,
    ): Flow<LoadingState<User>>

    public fun updateBannerImage(
        userId: String,
        uri: String,
    ): Flow<LoadingState<User>>

    public suspend fun clearAvatarImage(userId: String)

    public suspend fun clearBannerImage(userId: String)

    public suspend fun addRole(
        userId: String,
        role: UserRole,
    )

    public suspend fun removeRole(
        userId: String,
        role: UserRole,
    )

    public suspend fun setRoles(
        userId: String,
        role: List<UserRole>,
    )

    public suspend fun addPermission(
        userId: String,
        permission: UserPermission,
    )

    public suspend fun removePermission(
        userId: String,
        permission: UserPermission,
    )

    public suspend fun setPermissions(
        userId: String,
        permissions: List<UserPermission>,
    )

    public suspend fun updatePresence(
        userId: String,
        status: UserHomePresenceStatus = UserHomePresenceStatus.UNKNOWN,
        hint: String? = null
    )

    public suspend fun addRelationship(
        userId: String,
        toId: String,
        value: String,
        details: String? = null
    )

    public suspend fun removeRelationship(
        userId: String,
        toId: String,
        value: String,
    )

    public suspend fun setRelationships(
        userId: String,
        relationships: List<UserRelationship>,
    )

    public suspend fun updateProfile(
        tagline: String? = null,
        bio: RichText? = null,
        links: List<UserLink> = emptyList(),
        fields: Map<String, String> = emptyMap(),
    )

    public suspend fun updateStatus(
        status: String,
        emoji: String? = null,
        startsAt: Instant? = null,
        endsAt: Instant? = null,
    )

    public suspend fun inviteUser(email: String): UserInvitation

    // TODO: Accepting/Declining invites - Unsure if we want to expose this - might be done implicitly through sign-in.

    public fun getInvitation(email: String): Flow<UserInvitation?>

    public fun getInvitations(): Flow<PagingData<UserInvitation>>

    public suspend fun requestAccess(
        email: String? = null,
        requestedUsername: String? = null,
        requestedDisplayName: String? = null,
        requestedMembershipType: HomeMembershipType = HomeMembershipType.MEMBER,
        reason: String? = null,
    ): UserAccessRequest

    public suspend fun approveRequest(requestId: String)

    public suspend fun denyRequest(requestId: String)

    public fun getRequest(email: String): Flow<UserAccessRequest?>

    public fun getRequests(): Flow<PagingData<UserAccessRequest>>
}
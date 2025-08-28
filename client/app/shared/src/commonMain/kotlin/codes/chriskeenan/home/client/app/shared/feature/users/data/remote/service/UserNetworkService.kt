package codes.chriskeenan.home.client.app.shared.feature.users.data.remote.service

import codes.chriskeenan.home.client.app.shared.core.data.network.annotation.AuthRequired
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.AccessRequestsPage
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.CreateAccessRequestRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.CreateInvitationRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.DecideAccessRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.InvitationsPage
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.ListAccessRequestsRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.ListInvitationsRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkListUsersRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkHomeUsersSummary
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUser
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserAccessRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserHomePresenceStatus
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserInvitation
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.RevokeAccessRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkSearchUsersRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.UpdateUserPermissionsRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.UpdateUserRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.UpdateUserRolesRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUsersPage
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.PATCH
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query

public interface UserNetworkService {
    // Users (all under "users/")
    @AuthRequired
    @POST("users")
    public suspend fun listUsers(
        @Body body: NetworkListUsersRequest
    ): NetworkUsersPage

    @AuthRequired
    @POST("users/search")
    public suspend fun searchUsers(
        @Body body: NetworkSearchUsersRequest
    ): NetworkUsersPage

    @AuthRequired
    @GET("user/{user_id}")
    public suspend fun getUser(@Path("user_id") userId: String): NetworkUser

    @AuthRequired
    @PATCH("user/{user_id}")
    public suspend fun updateUser(
        @Path("user_id") userId: String,
        @Body body: UpdateUserRequest
    ): NetworkUser

    @AuthRequired
    @POST("users/{user_id}/roles")
    public suspend fun setUserRoles(
        @Path("user_id") userId: String,
        @Body body: UpdateUserRolesRequest
    ): NetworkUser

    @AuthRequired
    @PATCH("users/{user_id}/permissions")
    public suspend fun updateUserPermissions(
        @Path("user_id") userId: String,
        @Body body: UpdateUserPermissionsRequest
    ): NetworkUser

    @AuthRequired
    @POST("users/{user_id}/revoke")
    public suspend fun revokeUserAccess(
        @Path("user_id") userId: String,
        @Body body: RevokeAccessRequest
    ): NetworkUser

    // Presence and summary
    @AuthRequired
    @GET("users/presence")
    public suspend fun listPresence(
        @Query("status") status: NetworkUserHomePresenceStatus? = null
    ): List<NetworkUser>

    @AuthRequired
    @GET("users/summary")
    public suspend fun getHomeUsersSummary(): NetworkHomeUsersSummary

    // Invitations
    @AuthRequired
    @POST("users/invitations")
    public suspend fun createInvitation(
        @Body body: CreateInvitationRequest
    ): NetworkUserInvitation

    // Optional lookup by email
    @AuthRequired
    @GET("users/invitations/lookup")
    public suspend fun getInvitation(
        @Query("email") email: String
    ): NetworkUserInvitation?

    @AuthRequired
    @POST("users/invitations/list")
    public suspend fun listInvitations(
        @Body body: ListInvitationsRequest
    ): InvitationsPage

    // Access Requests
    @AuthRequired
    @POST("users/access/requests/list")
    public suspend fun listAccessRequests(
        @Body body: ListAccessRequestsRequest
    ): AccessRequestsPage

    @AuthRequired
    @POST("users/access/requests")
    public suspend fun createAccessRequest(
        @Body body: CreateAccessRequestRequest
    ): NetworkUserAccessRequest

    @AuthRequired
    @GET("users/access/requests/{request_id}")
    public suspend fun getAccessRequest(
        @Path("request_id") requestId: String
    ): NetworkUserAccessRequest

    @AuthRequired
    @POST("users/access/requests/{request_id}/approve")
    public suspend fun approveAccessRequest(
        @Path("request_id") requestId: String,
        @Body body: DecideAccessRequest
    ): NetworkUserAccessRequest

    @AuthRequired
    @POST("users/access/requests/{request_id}/deny")
    public suspend fun denyAccessRequest(
        @Path("request_id") requestId: String,
        @Body body: DecideAccessRequest
    ): NetworkUserAccessRequest
}

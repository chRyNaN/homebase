package codes.chriskeenan.home.client.app.shared.feature.users.data.remote.service

import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.AccessRequestsPage
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.CreateAccessRequestRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.CreateInvitationRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.DecideAccessRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.InvitationsPage
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.ListAccessRequestsRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.ListInvitationsRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.ListUsersRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkHomeUsersSummary
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUser
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserAccessRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserHomePresenceStatus
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserInvitation
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.RevokeAccessRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.SearchUsersRequest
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
    @POST("users/list")
    public suspend fun listUsers(
        @Body body: ListUsersRequest
    ): NetworkUsersPage

    @POST("users/search")
    public suspend fun searchUsers(
        @Body body: SearchUsersRequest
    ): NetworkUsersPage

    @GET("users/{user_id}")
    public suspend fun getUser(@Path("user_id") userId: String): NetworkUser

    @PATCH("users/{user_id}")
    public suspend fun updateUser(
        @Path("user_id") userId: String,
        @Body body: UpdateUserRequest
    ): NetworkUser

    @DELETE("users/{user_id}")
    public suspend fun deleteUser(@Path("user_id") userId: String)

    @POST("users/{user_id}/roles")
    public suspend fun setUserRoles(
        @Path("user_id") userId: String,
        @Body body: UpdateUserRolesRequest
    ): NetworkUser

    @PATCH("users/{user_id}/permissions")
    public suspend fun updateUserPermissions(
        @Path("user_id") userId: String,
        @Body body: UpdateUserPermissionsRequest
    ): NetworkUser

    @POST("users/{user_id}/revoke")
    public suspend fun revokeUserAccess(
        @Path("user_id") userId: String,
        @Body body: RevokeAccessRequest
    ): NetworkUser

    // Presence and summary
    @GET("users/presence")
    public suspend fun listPresence(
        @Query("status") status: NetworkUserHomePresenceStatus? = null
    ): List<NetworkUser>

    @GET("users/summary")
    public suspend fun getHomeUsersSummary(): NetworkHomeUsersSummary

    // Invitations
    @POST("users/invitations")
    public suspend fun createInvitation(
        @Body body: CreateInvitationRequest
    ): NetworkUserInvitation

    // Optional lookup by email
    @GET("users/invitations/lookup")
    public suspend fun getInvitation(
        @Query("email") email: String
    ): NetworkUserInvitation?

    @POST("users/invitations/list")
    public suspend fun listInvitations(
        @Body body: ListInvitationsRequest
    ): InvitationsPage

    // Access Requests
    @POST("users/access/requests/list")
    public suspend fun listAccessRequests(
        @Body body: ListAccessRequestsRequest
    ): AccessRequestsPage

    @POST("users/access/requests")
    public suspend fun createAccessRequest(
        @Body body: CreateAccessRequestRequest
    ): NetworkUserAccessRequest

    @GET("users/access/requests/{request_id}")
    public suspend fun getAccessRequest(
        @Path("request_id") requestId: String
    ): NetworkUserAccessRequest

    @POST("users/access/requests/{request_id}/approve")
    public suspend fun approveAccessRequest(
        @Path("request_id") requestId: String,
        @Body body: DecideAccessRequest
    ): NetworkUserAccessRequest

    @POST("users/access/requests/{request_id}/deny")
    public suspend fun denyAccessRequest(
        @Path("request_id") requestId: String,
        @Body body: DecideAccessRequest
    ): NetworkUserAccessRequest
}

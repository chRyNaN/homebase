package codes.chriskeenan.home.client.app.shared.feature.users.data.remote.service

import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserAccessRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserAccessRequestStatus
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkHomeAccessState
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.CreateAccessRequestRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.DecideAccessRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkHomeUsersSummary
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkHomeMembershipType
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserHomePresenceStatus
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.RevokeAccessRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.UpdateUserPermissionsRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.UpdateUserRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.UpdateUserRolesRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUser
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserRole
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.PATCH
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query

public interface UserNetworkService {
    // Users
    @GET("users")
    public suspend fun listUsers(
        @Query("role") role: NetworkUserRole? = null,
        @Query("membership_type") membershipType: NetworkHomeMembershipType? = null,
        @Query("access_state") accessState: NetworkHomeAccessState? = null,
        @Query("present") present: Boolean? = null
    ): List<NetworkUser>

    @GET("user/{user_id}")
    public suspend fun getUser(@Path("user_id") userId: String): NetworkUser

    @PATCH("user/{user_id}")
    public suspend fun updateUser(
        @Path("user_id") userId: String,
        @Body body: UpdateUserRequest
    ): NetworkUser

    @DELETE("user/{user_id}")
    public suspend fun deleteUser(@Path("user_id") userId: String)

    @POST("user/{user_id}/roles")
    public suspend fun setUserRoles(
        @Path("user_id") userId: String,
        @Body body: UpdateUserRolesRequest
    ): NetworkUser

    @PATCH("user/{user_id}/permissions")
    public suspend fun updateUserPermissions(
        @Path("user_id") userId: String,
        @Body body: UpdateUserPermissionsRequest
    ): NetworkUser

    @POST("user/{user_id}/revoke")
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
}

public interface AccessRequestsApi {
    @GET("users/access/requests")
    public suspend fun listAccessRequests(
        @Query("status") status: NetworkUserAccessRequestStatus? = null
    ): List<NetworkUserAccessRequest>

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

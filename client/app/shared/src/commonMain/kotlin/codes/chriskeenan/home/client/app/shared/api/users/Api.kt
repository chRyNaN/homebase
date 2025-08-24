package codes.chriskeenan.home.client.app.shared.api.users

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.PATCH
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query

public interface UsersApi {
    // Users
    @GET("users")
    public suspend fun listUsers(
        @Query("role") role: UserRole? = null,
        @Query("membership_type") membershipType: MembershipType? = null,
        @Query("access_state") accessState: AccessState? = null,
        @Query("present") present: Boolean? = null
    ): List<User>

    @GET("users/{user_id}")
    public suspend fun getUser(@Path("user_id") userId: String): User

    @PATCH("users/{user_id}")
    public suspend fun updateUser(
        @Path("user_id") userId: String,
        @Body body: UpdateUserRequest
    ): User

    @DELETE("users/{user_id}")
    public suspend fun deleteUser(@Path("user_id") userId: String)

    @POST("users/{user_id}/roles")
    public suspend fun setUserRoles(
        @Path("user_id") userId: String,
        @Body body: UpdateUserRolesRequest
    ): User

    @PATCH("users/{user_id}/permissions")
    public suspend fun updateUserPermissions(
        @Path("user_id") userId: String,
        @Body body: UpdateUserPermissionsRequest
    ): User

    @POST("users/{user_id}/revoke")
    public suspend fun revokeUserAccess(
        @Path("user_id") userId: String,
        @Body body: RevokeAccessRequest
    ): User

    // Presence and summary
    @GET("users/presence")
    public suspend fun listPresence(
        @Query("status") status: PresenceStatus? = null
    ): List<User>

    @GET("users/summary")
    public suspend fun getHomeUsersSummary(): HomeUsersSummary
}

public interface AccessRequestsApi {
    @GET("users/access/requests")
    public suspend fun listAccessRequests(
        @Query("status") status: AccessRequestStatus? = null
    ): List<AccessRequest>

    @POST("users/access/requests")
    public suspend fun createAccessRequest(
        @Body body: CreateAccessRequestRequest
    ): AccessRequest

    @GET("users/access/requests/{request_id}")
    public suspend fun getAccessRequest(
        @Path("request_id") requestId: String
    ): AccessRequest

    @POST("users/access/requests/{request_id}/approve")
    public suspend fun approveAccessRequest(
        @Path("request_id") requestId: String,
        @Body body: DecideAccessRequest
    ): AccessRequest

    @POST("users/access/requests/{request_id}/deny")
    public suspend fun denyAccessRequest(
        @Path("request_id") requestId: String,
        @Body body: DecideAccessRequest
    ): AccessRequest
}

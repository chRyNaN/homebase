package codes.chriskeenan.home.server.backend.feature.adguard.data.service

import codes.chriskeenan.home.server.backend.feature.adguard.data.model.Client
import codes.chriskeenan.home.server.backend.feature.adguard.data.model.Clients
import codes.chriskeenan.home.server.backend.feature.adguard.data.model.QueryLogResponse
import codes.chriskeenan.home.server.backend.feature.adguard.data.model.RemoveClientRequestBody
import codes.chriskeenan.home.server.backend.feature.adguard.data.model.StatsResponse
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Query

public interface AdGuardHomeNetworkService {

    /**
     * Fetches query logs with optional filters supported by AdGuardHome.
     * Maps to GET /control/querylog
     *
     * @param [limit] Maximum number of entries to return (default: 1000).
     * @param [olderThan] Fetch entries older than this ISO 8601 timestamp (optional). Mapped to `older_than`.
     * @param [client] Filter by client IP or name using the `search` parameter (optional).
     * @param [responseStatus] Filter by result type (e.g., "filtered", "not_filtered", "all"). Mapped to `response_status`.
     *
     * @return QueryLogResponse containing the filtered log entries.
     */
    @GET("control/querylog")
    public suspend fun getQueryLog(
        @Query("limit") limit: Int = 1000,
        @Query("older_than") olderThan: String? = null,
        @Query("search") client: String? = null,
        @Query("response_status") responseStatus: String? = null
    ): QueryLogResponse

    /**
     * Fetches the list of current clients in AdGuardHome.
     * Maps to GET /control/clients
     *
     * @return Clients containing all registered clients.
     */
    @GET("control/clients")
    public suspend fun getClients(): Clients

    /**
     * Adds a client in AdGuardHome.
     * Maps to POST /control/clients/add
     */
    @POST("control/clients/add")
    public suspend fun addClient(@Body client: Client)

    /**
     * Updates a client in AdGuardHome.
     * Maps to POST /control/clients/update
     */
    @POST("control/clients/update")
    public suspend fun updateClient(@Body client: Client)

    /**
     * Removes a client from AdGuardHome using request body.
     * Maps to POST /control/clients/delete
     */
    @POST("control/clients/delete")
    public suspend fun removeClient(@Body body: RemoveClientRequestBody)

    /**
     * Removes a client from AdGuardHome by its identifier (e.g., tunnel IP).
     * Convenience wrapper around the body-based endpoint.
     *
     * @param [clientId] The client identifier to remove (e.g., "10.0.0.2").
     *
     * @return 'true' if successful, 'false' otherwise.
     */
    public suspend fun removeClient(clientId: String): Boolean = try {
        removeClient(RemoveClientRequestBody(clientId))
        true
    } catch (e: Throwable) {
        false
    }

    /**
     * Fetches statistics from AdGuardHome.
     * Maps to GET /control/stats
     */
    @GET("control/stats")
    public suspend fun getStats(): StatsResponse

    /**
     * Clears the query log.
     * Maps to POST /control/querylog/clear
     */
    @POST("control/querylog/clear")
    public suspend fun clearQueryLog()

    /**
     * Enables AdGuardHome protection.
     * Maps to POST /control/protection/enable
     */
    @POST("control/protection/enable")
    public suspend fun enableProtection()

    /**
     * Disables AdGuardHome protection.
     * Maps to POST /control/protection/disable
     */
    @POST("control/protection/disable")
    public suspend fun disableProtection()

    /**
     * Removes multiple clients by their identifiers.
     *
     * @param [clientIds] List of client identifiers to remove.
     *
     * @return Map of client ID to removal success (true/false).
     */
    public suspend fun removeClients(clientIds: List<String>): Map<String, Boolean> =
        clientIds.associateWith { removeClient(it) }
}
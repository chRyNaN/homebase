package codes.chriskeenan.home.server.backend.feature.adguard.data.service

import codes.chriskeenan.home.server.backend.feature.adguard.data.model.Clients
import codes.chriskeenan.home.server.backend.feature.adguard.data.model.QueryLogResponse

public interface AdGuardHomeNetworkService {

    /**
     * Fetches query logs with optional filters supported by AdGuardHome.
     *
     * @param [limit] Maximum number of entries to return (default: 1000).
     *
     * @param [olderThan] Fetch entries older than this ISO 8601 timestamp (optional).
     *
     * @param [client] Filter by client IP (e.g., "10.0.0.2") using the search parameter.
     *
     * @param [responseStatus] Filter by result type (e.g., "filtered", "not_filtered", "all").
     *
     * @return QueryLogResponse containing the filtered log entries.
     */
    public suspend fun getQueryLog(
        limit: Int = 1000,
        olderThan: String? = null,
        client: String? = null,
        responseStatus: String? = null
    ): QueryLogResponse

    /**
     * Fetches the list of current clients in AdGuardHome.
     *
     * @return ClientsResponse containing all registered clients.
     */
    public suspend fun getClients(): Clients

    /**
     * Removes a client from AdGuardHome by its identifier (e.g., tunnel IP).
     *
     * @param [clientId] The client identifier to remove (e.g., "10.0.0.2").
     *
     * @return 'true' if successful, 'false' if the client wasn’t found or an error occurred.
     */
    public suspend fun removeClient(clientId: String): Boolean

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
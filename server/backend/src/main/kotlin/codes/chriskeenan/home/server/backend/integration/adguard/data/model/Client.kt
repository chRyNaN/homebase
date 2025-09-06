package codes.chriskeenan.home.server.backend.integration.adguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class Client public constructor(
    @SerialName(value = "name") public val name: String? = null,
    /* IP, CIDR, MAC, or ClientID. */
    @SerialName(value = "ids") public val ids: List<String>? = null,
    @SerialName(value = "use_global_settings") public val useGlobalSettings: Boolean? = null,
    @SerialName(value = "filtering_enabled") public val filteringEnabled: Boolean? = null,
    @SerialName(value = "parental_enabled") public val parentalEnabled: Boolean? = null,
    @SerialName(value = "safebrowsing_enabled") public val safebrowsingEnabled: Boolean? = null,
    @SerialName(value = "safe_search") public val safeSearch: codes.chriskeenan.home.server.backend.integration.adguard.data.model.SafeSearchConfig? = null,
    @SerialName(value = "use_global_blocked_services") public val useGlobalBlockedServices: Boolean? = null,
    @SerialName(value = "blocked_services_schedule") public val blockedServicesSchedule: codes.chriskeenan.home.server.backend.integration.adguard.data.model.Schedule? = null,
    @SerialName(value = "blocked_services") public val blockedServices: List<String>? = null,
    @SerialName(value = "upstreams") public val upstreams: List<String>? = null,
    @SerialName(value = "tags") public val tags: List<String>? = null,
    /* NOTE: If `ignore_querylog` is not set in HTTP API `GET /clients/add` request then default value (false) will be used.  If `ignore_querylog` is not set in HTTP API `GET /clients/update` request then the existing value will not be changed.  This behaviour can be changed in the future versions.  */
    @SerialName(value = "ignore_querylog") public val ignoreQuerylog: Boolean? = null,
    /* NOTE: If `ignore_statistics` is not set in HTTP API `GET /clients/add` request then default value (false) will be used.  If `ignore_statistics` is not set in HTTP API `GET /clients/update` request then the existing value will not be changed.  This behaviour can be changed in the future versions.  */
    @SerialName(value = "ignore_statistics") public val ignoreStatistics: Boolean? = null,
    /* NOTE: If `upstreams_cache_enabled` is not set in HTTP API `GET /clients/add` request then default value (false) will be used.  If `upstreams_cache_enabled` is not set in HTTP API `GET /clients/update` request then the existing value will not be changed.  This behaviour can be changed in the future versions.  */
    @SerialName(value = "upstreams_cache_enabled") public val upstreamsCacheEnabled: Boolean? = null,
    /* NOTE: If `upstreams_cache_enabled` is not set in HTTP API `GET /clients/update` request then the existing value will not be changed.  This behaviour can be changed in the future versions.  */
    @SerialName(value = "upstreams_cache_size") public val upstreamsCacheSize: Int? = null
)
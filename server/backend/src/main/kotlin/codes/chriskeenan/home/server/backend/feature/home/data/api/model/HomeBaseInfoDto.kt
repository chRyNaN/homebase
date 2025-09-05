package codes.chriskeenan.home.server.backend.feature.home.data.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class HomeBaseInfoDto public constructor(
    @SerialName(value = "protocol") public val protocol: String,
    @SerialName(value = "version") public val version: String,
    @SerialName(value = "host") public val host: String, // home.example.com
    @SerialName(value = "base_uri") public val base: String, // https://home.example.com:8080/
    @SerialName(value = "app_links") public val appLinks: HomeBaseInfoAppLinksDto? = null,
    @SerialName(value = "name") public val name: String,
    @SerialName(value = "description") public val description: String? = null,
    @SerialName(value = "features") public val features: List<HomeBaseFeatureDto> = emptyList(),
    @SerialName(value = "auth") public val auth: HomeBaseAuthInfoDto? = null,
)
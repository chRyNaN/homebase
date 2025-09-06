package codes.chriskeenan.home.server.backend.integration.adguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class SafeSearchConfig public constructor(
    @SerialName(value = "enabled") public val enabled: Boolean? = null,
    @SerialName(value = "bing") public val bing: Boolean? = null,
    @SerialName(value = "duckduckgo") public val duckduckgo: Boolean? = null,
    @SerialName(value = "ecosia") public val ecosia: Boolean? = null,
    @SerialName(value = "google") public val google: Boolean? = null,
    @SerialName(value = "pixabay") public val pixabay: Boolean? = null,
    @SerialName(value = "yandex") public val yandex: Boolean? = null,
    @SerialName(value = "youtube") public val youtube: Boolean? = null
)
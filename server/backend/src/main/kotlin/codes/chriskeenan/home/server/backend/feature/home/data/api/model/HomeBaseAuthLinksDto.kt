package codes.chriskeenan.home.server.backend.feature.home.data.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public sealed class HomeBaseAuthLinksDto

@Serializable
@SerialName(value = "oauth")
public data class HomeBaseOAuthLinksDto public constructor(
    @SerialName(value = "configuration") public val configurationUri: String,
    @SerialName(value = "auth") public val authUri: String,
) : HomeBaseAuthLinksDto()
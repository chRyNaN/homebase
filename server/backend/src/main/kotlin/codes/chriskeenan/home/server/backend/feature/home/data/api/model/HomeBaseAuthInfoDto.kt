package codes.chriskeenan.home.server.backend.feature.home.data.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class HomeBaseAuthInfoDto public constructor(
    @SerialName(value = "methods") public val methods: List<HomeBaseAuthMethodDto> = emptyList(),
    @SerialName(value = "links") public val links: List<HomeBaseAuthLinksDto> = emptyList(),
)
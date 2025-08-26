package codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model

import androidx.compose.ui.text.AnnotatedString
import com.mooncloak.kodetools.compose.serialization.AnnotatedStringSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkUserProfile public constructor(
    @SerialName(value = "tagline") public val tagline: String? = null,
    @SerialName(value = "bio") @Serializable(with = AnnotatedStringSerializer::class) public val bio: AnnotatedString? = null,
    @SerialName(value = "links") public val links: List<NetworkUserLink> = emptyList(),
    @SerialName(value = "fields") public val fields: Map<String, String> = emptyMap(),
)
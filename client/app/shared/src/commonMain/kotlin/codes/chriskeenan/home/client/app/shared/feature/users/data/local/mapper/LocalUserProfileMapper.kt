package codes.chriskeenan.home.client.app.shared.feature.users.data.local.mapper

import androidx.compose.ui.text.AnnotatedString
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserProfile
import codes.chriskeenan.home.client.app.shared.feature.users.data.model.UserLink
import codeschriskeenanhomeclientappsharedfeatureusersdatalocaldb.User_profile
import com.mooncloak.kodetools.compose.serialization.AnnotatedStringSerializer
import kotlinx.serialization.builtins.MapSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json

public fun User_profile.toUserProfile(
    links: List<UserLink> = emptyList(),
    json: Json = Json
): UserProfile = UserProfile(
    tagline = this.tagline,
    bio = this.bio_json?.let { json.decodeFromString(AnnotatedStringSerializer, it) },
    links = links,
    fields = this.fields_json?.let {
        runCatching {
            json.decodeFromString(MapSerializer(String.serializer(), String.serializer()), it)
        }.getOrElse { emptyMap() }
    } ?: emptyMap()
)

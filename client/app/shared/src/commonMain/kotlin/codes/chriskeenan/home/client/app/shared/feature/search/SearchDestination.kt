package codes.chriskeenan.home.client.app.shared.feature.search

import codes.chriskeenan.home.client.app.shared.navigation.Destination
import kotlinx.serialization.Serializable

@Serializable
public data class SearchDestination public constructor(
    public val query: String? = null
) : Destination
package codes.chriskeenan.home.server.backend.feature.oauth.data.service

import codes.chriskeenan.home.server.backend.feature.oauth.api.model.OAuthIntrospectionRequestDto
import codes.chriskeenan.home.server.backend.feature.oauth.api.model.OAuthIntrospectionResponseDto
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Url
import kotlinx.serialization.json.JsonElement

internal interface OAuthNetworkService {

    @POST
    suspend fun introspectToken(
        @Url url: String,
        @Body body: OAuthIntrospectionRequestDto,
    ): OAuthIntrospectionResponseDto

    @GET("/.well-known/openid-configuration")
    suspend fun getDiscoveryConfiguration(): JsonElement
}
package codes.chriskeenan.home.server.backend.integration.oauth.service

import codes.chriskeenan.home.server.backend.integration.oauth.model.OAuthIntrospectionRequestDto
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Url

internal interface OAuthApiService {

    @POST
    suspend fun introspectToken(
        @Url url: String,
        @Body body: OAuthIntrospectionRequestDto,
    )
}
package codes.chriskeenan.home.server.backend.feature.auth.data.service

import codes.chriskeenan.home.server.backend.feature.auth.data.oauth.model.OAuthIntrospectionRequestDto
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
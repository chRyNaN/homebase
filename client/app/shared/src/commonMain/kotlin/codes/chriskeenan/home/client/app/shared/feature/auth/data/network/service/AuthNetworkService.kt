package codes.chriskeenan.home.client.app.shared.feature.auth.data.network.service

import codes.chriskeenan.home.client.app.shared.core.data.network.annotation.AuthRequired
import codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model.NetworkAuthPasskeyRegistrationOptionsRequestBody
import codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model.NetworkAuthPasskeyRegistrationsOptionsResponseBody
import codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model.NetworkAuthResult
import codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model.NetworkAuthSession
import codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model.NetworkMagicLinkRequestResult
import codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model.NetworkPasskeyOptions
import codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model.PasskeyBeginRequest
import codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model.PasskeyFinishRequest
import codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model.RegisterRequest
import codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model.RequestMagicLinkRequest
import codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model.VerifyOtpRequest
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.POST

/**
 * Authentication API supporting registration, magic link (OTP) and passkey flows.
 */
public interface AuthNetworkService {

    @POST("auth/passkey/registration/options")
    public suspend fun beginPasskeyRegistration(
        @Body body: NetworkAuthPasskeyRegistrationOptionsRequestBody
    ): NetworkAuthPasskeyRegistrationsOptionsResponseBody

    @POST("auth/passkey/registration/verify")
    public suspend fun finishPasskeyRegistration()

    @POST("auth/passkey/authentication/options")
    public suspend fun beginPasskeyAuthentication()

    @POST("auth/passkey/authentication/verify")
    public suspend fun finishPasskeyAuthentication()

    // Registration
    @POST("auth/register")
    public suspend fun register(
        @Body body: RegisterRequest
    ): NetworkAuthResult

    // Magic Link (OTP) Flow
    @POST("auth/magic_link/request")
    public suspend fun requestMagicLink(
        @Body body: RequestMagicLinkRequest
    ): NetworkMagicLinkRequestResult

    @POST("auth/magic_link/verify")
    public suspend fun verifyOtp(
        @Body body: VerifyOtpRequest
    ): NetworkAuthResult

    // Passkey Flow
    @POST("auth/passkey/begin")
    public suspend fun beginPasskeySignIn(
        @Body body: PasskeyBeginRequest
    ): NetworkPasskeyOptions

    @POST("auth/passkey/finish")
    public suspend fun finishPasskeySignIn(
        @Body body: PasskeyFinishRequest
    ): NetworkAuthResult

    // Session
    @AuthRequired
    @GET("auth/session")
    public suspend fun getSession(): NetworkAuthSession

    @AuthRequired
    @POST("auth/signout")
    public suspend fun signOut()
}

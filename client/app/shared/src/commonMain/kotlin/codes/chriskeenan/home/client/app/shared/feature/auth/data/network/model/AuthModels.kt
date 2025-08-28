package codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model

import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUser
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserAccessRequest
import codes.chriskeenan.home.client.app.shared.feature.users.data.remote.model.NetworkUserInvitation
import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Network models for Authentication API.
 */

@Serializable
public data class NetworkAuthSession public constructor(
    @SerialName("session_id") public val sessionId: String,
    @SerialName("user") public val user: NetworkUser,
    @SerialName("access_token") public val accessToken: String,
    @SerialName("refresh_token") public val refreshToken: String? = null,
    @SerialName("expires_at") public val expiresAt: Instant? = null,
    // Arbitrary extensions
    @SerialName("metadata") public val metadata: Map<String, JsonElement>? = null
)

/**
 * High-level auth status for the client after attempting an auth flow.
 */
@Serializable
public enum class NetworkAuthStatus {
    // User has a valid session and may access the app
    @SerialName("signed_in")
    SIGNED_IN,

    // A magic link (OTP) was sent; user must verify the code
    @SerialName("otp_sent")
    OTP_SENT,

    // Registration completed but no invitation found: access request is pending admin decision
    @SerialName("pending_access_request")
    PENDING_ACCESS_REQUEST,

    // Registration completed and invitation exists/was accepted => access granted (treated similar to SIGNED_IN)
    @SerialName("invited")
    INVITED,

    // Generic unauthenticated state
    @SerialName("signed_out")
    SIGNED_OUT
}

/**
 * Common response envelope for auth flows. Depending on [status], only a subset of fields will be present.
 */
@Serializable
public data class NetworkAuthResult public constructor(
    @SerialName("status") public val status: NetworkAuthStatus,
    @SerialName("session") public val session: NetworkAuthSession? = null,
    @SerialName("access_request") public val accessRequest: NetworkUserAccessRequest? = null,
    @SerialName("invitation") public val invitation: NetworkUserInvitation? = null,
    // Optional message for UX
    @SerialName("message") public val message: String? = null
)

/**
 * Result of initiating a magic link (OTP) flow.
 */
@Serializable
public data class NetworkMagicLinkRequestResult public constructor(
    @SerialName("sent") public val sent: Boolean,
    @SerialName("delivery_channel") public val deliveryChannel: String = "email",
    @SerialName("expires_at") public val expiresAt: Instant? = null,
    @SerialName("message") public val message: String? = null
)

/**
 * Passkey/WebAuthn publicKeyCredentialRequestOptions or creation options. Kept as Json for portability.
 */
@Serializable
public data class NetworkPasskeyOptions public constructor(
    // Usually the WebAuthn options structure
    @SerialName("options") public val options: JsonElement
)

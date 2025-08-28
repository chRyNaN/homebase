package codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class RegisterRequest public constructor(
    @SerialName("email") public val email: String,
    @SerialName("username") public val username: String? = null,
    @SerialName("display_name") public val displayName: String? = null,
    // Optional: client metadata / device info
    @SerialName("traits") public val traits: JsonElement? = null
)

@Serializable
public data class RequestMagicLinkRequest public constructor(
    @SerialName("email") public val email: String
)

@Serializable
public data class VerifyOtpRequest public constructor(
    @SerialName("email") public val email: String,
    @SerialName("code") public val code: String
)

@Serializable
public data class PasskeyBeginRequest public constructor(
    // Identifier such as email or username to scope the challenge
    @SerialName("identifier") public val identifier: String
)

@Serializable
public data class PasskeyFinishRequest public constructor(
    // The assertion response payload from WebAuthn, opaque to the server model here
    @SerialName("assertion") public val assertion: JsonElement,
    // Optional: link to a previous begin transaction id
    @SerialName("transaction_id") public val transactionId: String? = null
)

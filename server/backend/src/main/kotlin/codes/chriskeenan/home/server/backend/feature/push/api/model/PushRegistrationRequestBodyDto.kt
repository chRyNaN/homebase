package codes.chriskeenan.home.server.backend.feature.push.api.model

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonClassDiscriminator
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@Serializable
@JsonClassDiscriminator(discriminator = "type")
@OptIn(ExperimentalSerializationApi::class)
public sealed class PushRegistrationRequestBodyDto {

    public abstract val clientInstantId: String?
}

@Serializable
@SerialName(value = "fcm")
public data class FcmPushRegistrationRequestBodyDto public constructor(
    @SerialName(value = "client_instance_id") override val clientInstantId: String? = null,
    @SerialName(value = "token") public val token: String,
    @SerialName(value = "app") public val app: PushRegistrationAndroidAppData? = null,
) : PushRegistrationRequestBodyDto()

@Serializable
@SerialName(value = "apns")
public data class ApnsPushRegistrationRequestBodyDto public constructor(
    @SerialName(value = "client_instance_id") override val clientInstantId: String? = null,
    @SerialName(value = "token") public val token: String,
    @SerialName(value = "app") public val app: PushRegistrationIosAppData? = null,
) : PushRegistrationRequestBodyDto()

@Serializable
@SerialName(value = "web_push")
public data class WebPushPushRegistrationRequestBodyDto public constructor(
    @SerialName(value = "client_instance_id") override val clientInstantId: String? = null,
    @SerialName(value = "subscription") public val subscription: WebPushSubscription,
    @SerialName(value = "user_agent") public val userAgent: String? = null,
) : PushRegistrationRequestBodyDto()

@Serializable
@SerialName(value = "custom")
public data class CustomPushRegistrationRequestBodyDto public constructor(
    @SerialName(value = "client_instance_id") override val clientInstantId: String? = null,
) : PushRegistrationRequestBodyDto()

@Serializable
public data class PushRegistrationAndroidAppData public constructor(
    @SerialName(value = "package_name") public val packageName: String,
    @SerialName(value = "environment") public val environment: String? = null,
)

@Serializable
public data class PushRegistrationIosAppData public constructor(
    @SerialName(value = "bundle_id") public val bundleId: String,
    @SerialName(value = "environment") public val environment: String? = null,
)

@Serializable
@OptIn(ExperimentalTime::class)
public data class WebPushSubscription public constructor(
    @SerialName(value = "endpoint") public val endpoint: String,
    @SerialName(value = "expires_at") public val expiresAt: Instant? = null,
    @SerialName(value = "keys") public val keys: WebPushSubscriptionKeys,
)

@Serializable
public data class WebPushSubscriptionKeys public constructor(
    @SerialName(value = "p256dh") public val p256dh: String,
    @SerialName(value = "auth") public val auth: String,
)
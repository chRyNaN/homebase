package codes.chriskeenan.home.server.backend.feature.push.api.model

import kotlinx.serialization.Serializable

@JvmInline
@Serializable
public value class PushRegistrationType public constructor(
    public val value: String
) {

    public companion object {

        public val FCM: PushRegistrationType = PushRegistrationType("fcm")
        public val APNS: PushRegistrationType = PushRegistrationType("apns")
        public val WEB_PUSH: PushRegistrationType = PushRegistrationType("web_push")
        public val CUSTOM: PushRegistrationType = PushRegistrationType("custom")
    }
}
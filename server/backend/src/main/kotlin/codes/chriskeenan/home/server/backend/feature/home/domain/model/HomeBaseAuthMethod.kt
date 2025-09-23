package codes.chriskeenan.home.server.backend.feature.home.domain.model

@JvmInline
public value class HomeBaseAuthMethod public constructor(
    public val value: String,
) {

    public companion object {
        public val OAUTH: HomeBaseAuthMethod = HomeBaseAuthMethod("oauth")
        public val PASSKEY: HomeBaseAuthMethod = HomeBaseAuthMethod("passkey")
        public val MAGIC_LINK_EMAIL: HomeBaseAuthMethod = HomeBaseAuthMethod("magic_link_email")
        public val MAGIC_LINK_SMS: HomeBaseAuthMethod = HomeBaseAuthMethod("magic_link_sms")
    }
}
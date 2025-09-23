package codes.chriskeenan.home.server.backend.app.config.feature

public data class FeaturesConfig public constructor(
    public val authentication: AuthenticationFeatureConfig,
    public val oauth: OAuthProviderConfig,
    public val users: UserFeatureConfig = UserFeatureConfig(),
    public val push: PushNotificationFeatureConfig = PushNotificationFeatureConfig(),
)
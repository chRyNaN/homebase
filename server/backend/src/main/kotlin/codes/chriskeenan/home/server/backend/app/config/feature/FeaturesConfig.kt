package codes.chriskeenan.home.server.backend.app.config.feature

public data class FeaturesConfig public constructor(
    public val auth: AuthFeatureConfig,
    public val users: UserFeatureConfig = UserFeatureConfig(),
    public val push: PushNotificationFeatureConfig = PushNotificationFeatureConfig(),
)
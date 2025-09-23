package codes.chriskeenan.home.server.backend.app.config.feature

public data class PushNotificationFeatureConfig public constructor(
    override val enabled: Boolean = true,
) : BackendFeatureConfig.Optional()
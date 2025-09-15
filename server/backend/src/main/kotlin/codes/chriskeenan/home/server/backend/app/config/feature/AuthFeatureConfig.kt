package codes.chriskeenan.home.server.backend.app.config.feature

import codes.chriskeenan.home.server.backend.app.config.OAuthProviderConfig

public data class AuthFeatureConfig public constructor(
    public val oauth: OAuthProviderConfig,
) : FeatureConfig.Required()
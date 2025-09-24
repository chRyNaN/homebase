package codes.chriskeenan.home.server.backend.app.config.feature

import codes.chriskeenan.home.server.backend.feature.authentication.domain.model.AccountIdentifierType

public data class AuthenticationFeatureConfig public constructor(
    public val supportedIdentifiers: Set<AccountIdentifierType> = setOf(
        AccountIdentifierType.EMAIL,
    ),
) : BackendFeatureConfig.Required()
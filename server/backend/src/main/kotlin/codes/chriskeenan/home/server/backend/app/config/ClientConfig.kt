package codes.chriskeenan.home.server.backend.app.config

import codes.chriskeenan.home.server.backend.feature.home.domain.model.AppLinks

public data class ClientConfig public constructor(
    public val appLinks: AppLinks? = null,
)
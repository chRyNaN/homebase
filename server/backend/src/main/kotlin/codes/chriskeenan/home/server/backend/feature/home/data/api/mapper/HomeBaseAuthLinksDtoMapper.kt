package codes.chriskeenan.home.server.backend.feature.home.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.home.data.api.model.HomeBaseAuthLinksDto
import codes.chriskeenan.home.server.backend.feature.home.data.api.model.HomeBaseOAuthLinksDto
import codes.chriskeenan.home.server.backend.feature.home.data.model.HomeBaseAuthLinks
import codes.chriskeenan.home.server.backend.feature.home.data.model.HomeBaseOAuthLinks

internal fun HomeBaseAuthLinksDto.toHomeBaseAuthLinks(): HomeBaseAuthLinks =
    when (this) {
        is HomeBaseOAuthLinksDto -> HomeBaseOAuthLinks(
            configurationUri = this.configurationUri,
            authUri = this.authUri,
        )
    }

internal fun HomeBaseAuthLinks.toHomeBaseAuthLinksDto(): HomeBaseAuthLinksDto =
    when (this) {
        is HomeBaseOAuthLinks -> HomeBaseOAuthLinksDto(
            configurationUri = this.configurationUri,
            authUri = this.authUri,
        )
    }

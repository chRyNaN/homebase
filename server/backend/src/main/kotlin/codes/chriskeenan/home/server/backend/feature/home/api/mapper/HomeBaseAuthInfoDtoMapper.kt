package codes.chriskeenan.home.server.backend.feature.home.api.mapper

import codes.chriskeenan.home.server.backend.feature.home.api.model.HomeBaseAuthInfoDto
import codes.chriskeenan.home.server.backend.feature.home.domain.model.HomeBaseAuthInfo

internal fun HomeBaseAuthInfoDto.toHomeBaseAuthInfo(): HomeBaseAuthInfo =
    HomeBaseAuthInfo(
        methods = this.methods.map { it.toHomeBaseAuthMethod() },
        links = this.links.map { it.toHomeBaseAuthLinks() },
    )

internal fun HomeBaseAuthInfo.toHomeBaseAuthInfoDto(): HomeBaseAuthInfoDto =
    HomeBaseAuthInfoDto(
        methods = this.methods.map { it.toHomeBaseAuthMethodDto() },
        links = this.links.map { it.toHomeBaseAuthLinksDto() },
    )
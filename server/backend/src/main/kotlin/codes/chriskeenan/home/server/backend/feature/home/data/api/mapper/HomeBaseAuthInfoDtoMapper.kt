package codes.chriskeenan.home.server.backend.feature.home.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.home.data.api.model.HomeBaseAuthInfoDto
import codes.chriskeenan.home.server.backend.feature.home.data.model.HomeBaseAuthInfo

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
package codes.chriskeenan.home.server.backend.feature.home.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.home.data.api.model.HomeBaseInfoDto
import codes.chriskeenan.home.server.backend.feature.home.data.model.HomeBaseInfo

internal fun HomeBaseInfoDto.toHomeBaseInfo(): HomeBaseInfo =
    HomeBaseInfo(
        protocol = this.protocol,
        version = this.version,
        host = this.host,
        base = this.base,
        appLinks = this.appLinks?.toHomeBaseInfoAppLinks(),
        name = this.name,
        description = this.description,
        features = this.features.map { it.toHomeBaseFeature() },
        auth = this.auth?.toHomeBaseAuthInfo()
    )

internal fun HomeBaseInfo.toHomeBaseInfoDto(): HomeBaseInfoDto =
    HomeBaseInfoDto(
        protocol = this.protocol,
        version = this.version,
        host = this.host,
        base = this.base,
        appLinks = this.appLinks?.toHomeBaseInfoAppLinksDto(),
        name = this.name,
        description = this.description,
        features = this.features.map { it.toHomeBaseFeatureDto() },
        auth = this.auth?.toHomeBaseAuthInfoDto()
    )
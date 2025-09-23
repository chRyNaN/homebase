package codes.chriskeenan.home.server.backend.feature.home.api.mapper

import codes.chriskeenan.home.server.backend.feature.home.api.model.HomeBaseAuthMethodDto
import codes.chriskeenan.home.server.backend.feature.home.domain.model.HomeBaseAuthMethod

internal fun HomeBaseAuthMethodDto.toHomeBaseAuthMethod(): HomeBaseAuthMethod =
    HomeBaseAuthMethod(value = this.value)

internal fun HomeBaseAuthMethod.toHomeBaseAuthMethodDto(): HomeBaseAuthMethodDto =
    HomeBaseAuthMethodDto(value = this.value)
package codes.chriskeenan.home.server.backend.feature.home.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.home.data.api.model.HomeBaseAuthMethodDto
import codes.chriskeenan.home.server.backend.feature.home.data.model.HomeBaseAuthMethod

internal fun HomeBaseAuthMethodDto.toHomeBaseAuthMethod(): HomeBaseAuthMethod =
    HomeBaseAuthMethod(value = this.value)

internal fun HomeBaseAuthMethod.toHomeBaseAuthMethodDto(): HomeBaseAuthMethodDto =
    HomeBaseAuthMethodDto(value = this.value)
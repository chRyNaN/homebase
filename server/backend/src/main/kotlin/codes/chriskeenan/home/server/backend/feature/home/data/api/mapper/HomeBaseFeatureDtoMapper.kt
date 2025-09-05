package codes.chriskeenan.home.server.backend.feature.home.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.home.data.api.model.HomeBaseFeatureDto
import codes.chriskeenan.home.server.backend.feature.home.data.model.HomeBaseFeature

internal fun HomeBaseFeatureDto.toHomeBaseFeature(): HomeBaseFeature =
    HomeBaseFeature(name = this.name)

internal fun HomeBaseFeature.toHomeBaseFeatureDto(): HomeBaseFeatureDto =
    HomeBaseFeatureDto(name = this.name)
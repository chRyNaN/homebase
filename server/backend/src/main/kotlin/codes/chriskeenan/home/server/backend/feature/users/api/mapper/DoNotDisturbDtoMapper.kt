package codes.chriskeenan.home.server.backend.feature.users.api.mapper

import codes.chriskeenan.home.server.backend.feature.users.api.model.DoNotDisturbDto
import codes.chriskeenan.home.server.backend.feature.users.domain.model.DoNotDisturb

internal fun DoNotDisturbDto.toDoNotDisturb(): DoNotDisturb =
    DoNotDisturb(
        enabled = this.enabled,
    )

internal fun DoNotDisturb.toDoNotDisturbDto(): DoNotDisturbDto =
    DoNotDisturbDto(
        enabled = this.enabled,
    )
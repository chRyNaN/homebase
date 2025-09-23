package codes.chriskeenan.home.server.backend.feature.home.api.mapper

import codes.chriskeenan.home.server.backend.feature.home.api.model.AppLinkDto
import codes.chriskeenan.home.server.backend.feature.home.api.model.AppLinkImagesDto
import codes.chriskeenan.home.server.backend.feature.home.api.model.AppLinkThemeDto
import codes.chriskeenan.home.server.backend.feature.home.api.model.AppLinkTypeDto
import codes.chriskeenan.home.server.backend.feature.home.api.model.HomeBaseInfoAppLinksDto
import codes.chriskeenan.home.server.backend.feature.home.domain.model.AppLink
import codes.chriskeenan.home.server.backend.feature.home.domain.model.AppLinkImages
import codes.chriskeenan.home.server.backend.feature.home.domain.model.AppLinkTheme
import codes.chriskeenan.home.server.backend.feature.home.domain.model.AppLinkType
import codes.chriskeenan.home.server.backend.feature.home.domain.model.HomeBaseInfoAppLinks

internal fun HomeBaseInfoAppLinksDto.toHomeBaseInfoAppLinks(): HomeBaseInfoAppLinks = HomeBaseInfoAppLinks(
    custom = this.custom?.map { it.toAppLink() },
    android = this.android?.map { it.toAppLink() },
    ios = this.ios?.map { it.toAppLink() },
    web = this.web?.map { it.toAppLink() },
    desktop = this.desktop?.map { it.toAppLink() },
)

internal fun HomeBaseInfoAppLinks.toHomeBaseInfoAppLinksDto(): HomeBaseInfoAppLinksDto = HomeBaseInfoAppLinksDto(
    custom = this.custom?.map { it.toAppLinkDto() },
    android = this.android?.map { it.toAppLinkDto() },
    ios = this.ios?.map { it.toAppLinkDto() },
    web = this.web?.map { it.toAppLinkDto() },
    desktop = this.desktop?.map { it.toAppLinkDto() },
)

internal fun AppLinkDto.toAppLink(): AppLink =
    AppLink(
        type = this.type.toAppLinkType(),
        name = this.name,
        uri = this.uri,
        displayName = this.displayName,
        description = this.description,
        images = this.images?.toAppLinkImages(),
        theme = this.theme?.toAppLinkTheme(),
        os = this.os,
        command = this.command,
        instructions = this.instructions,
        packageName = this.packageName,
        bundleId = this.bundleId,
        manifestUri = this.manifestUri,
    )

internal fun AppLink.toAppLinkDto(): AppLinkDto =
    AppLinkDto(
        type = this.type.toAppLinkTypeDto(),
        name = this.name,
        uri = this.uri,
        displayName = this.displayName,
        description = this.description,
        images = this.images?.toAppLinkImagesDto(),
        theme = this.theme?.toAppLinkThemeDto(),
        os = this.os,
        command = this.command,
        instructions = this.instructions,
        packageName = this.packageName,
        bundleId = this.bundleId,
        manifestUri = this.manifestUri,
    )

internal fun AppLinkTypeDto.toAppLinkType(): AppLinkType =
    AppLinkType(value = this.value)

internal fun AppLinkType.toAppLinkTypeDto(): AppLinkTypeDto =
    AppLinkTypeDto(value = this.value)

internal fun AppLinkImagesDto.toAppLinkImages(): AppLinkImages =
    AppLinkImages(
        icon = this.icon,
        banner = this.banner,
        storeBadge = this.storeBadge,
        screenshots = this.screenshots,
    )

internal fun AppLinkImages.toAppLinkImagesDto(): AppLinkImagesDto =
    AppLinkImagesDto(
        icon = this.icon,
        banner = this.banner,
        storeBadge = this.storeBadge,
        screenshots = this.screenshots,
    )

internal fun AppLinkThemeDto.toAppLinkTheme(): AppLinkTheme =
    AppLinkTheme(
        primary = this.primary,
        onPrimary = this.onPrimary,
        secondary = this.secondary,
        onSecondary = this.onSecondary,
        tertiary = this.tertiary,
        onTertiary = this.onTertiary,
        background = this.background,
        onBackground = this.onBackground,
    )

internal fun AppLinkTheme.toAppLinkThemeDto(): AppLinkThemeDto =
    AppLinkThemeDto(
        primary = this.primary,
        onPrimary = this.onPrimary,
        secondary = this.secondary,
        onSecondary = this.onSecondary,
        tertiary = this.tertiary,
    )
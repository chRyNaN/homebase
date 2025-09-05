package codes.chriskeenan.home.server.backend.feature.home.data.api.mapper

import codes.chriskeenan.home.server.backend.feature.home.data.api.model.HomeBaseInfoAndroidAppLinksDto
import codes.chriskeenan.home.server.backend.feature.home.data.api.model.HomeBaseInfoAppLinksDto
import codes.chriskeenan.home.server.backend.feature.home.data.api.model.HomeBaseInfoDesktopAppLinksDto
import codes.chriskeenan.home.server.backend.feature.home.data.api.model.HomeBaseInfoIosAppLinksDto
import codes.chriskeenan.home.server.backend.feature.home.data.api.model.HomeBaseInfoWebLinksDto
import codes.chriskeenan.home.server.backend.feature.home.data.model.HomeBaseInfoAndroidAppLinks
import codes.chriskeenan.home.server.backend.feature.home.data.model.HomeBaseInfoAppLinks
import codes.chriskeenan.home.server.backend.feature.home.data.model.HomeBaseInfoDesktopAppLinks
import codes.chriskeenan.home.server.backend.feature.home.data.model.HomeBaseInfoIosAppLinks
import codes.chriskeenan.home.server.backend.feature.home.data.model.HomeBaseInfoWebLinks

internal fun HomeBaseInfoAppLinksDto.toHomeBaseInfoAppLinks(): HomeBaseInfoAppLinks = HomeBaseInfoAppLinks(
    custom = this.custom,
    android = this.android?.toHomeBaseInfoAndroidAppLinks(),
    ios = this.ios?.toHomeBaseInfoIosAppLinks(),
    web = this.web?.toHomeBaseInfoWebLinks(),
    desktop = this.desktop?.toHomeBaseInfoDesktopAppLinks(),
)

internal fun HomeBaseInfoAppLinks.toHomeBaseInfoAppLinksDto(): HomeBaseInfoAppLinksDto = HomeBaseInfoAppLinksDto(
    custom = this.custom,
)

internal fun HomeBaseInfoAndroidAppLinksDto.toHomeBaseInfoAndroidAppLinks(): HomeBaseInfoAndroidAppLinks =
    HomeBaseInfoAndroidAppLinks(
        direct = this.direct,
        googlePlay = this.googlePlay,
        amazonAppstore = this.amazonAppstore,
        samsungGalaxyStore = this.samsungGalaxyStore,
        microsoftStore = this.microsoftStore,
        fdroid = this.fdroid,
    )

internal fun HomeBaseInfoAndroidAppLinks.toHomeBaseInfoAndroidAppLinksDto(): HomeBaseInfoAndroidAppLinksDto =
    HomeBaseInfoAndroidAppLinksDto(
        direct = this.direct,
        googlePlay = this.googlePlay,
        amazonAppstore = this.amazonAppstore,
        samsungGalaxyStore = this.samsungGalaxyStore,
        microsoftStore = this.microsoftStore,
        fdroid = this.fdroid,
    )

internal fun HomeBaseInfoIosAppLinksDto.toHomeBaseInfoIosAppLinks(): HomeBaseInfoIosAppLinks = HomeBaseInfoIosAppLinks(
    appStore = this.appStore,
)

internal fun HomeBaseInfoIosAppLinks.toHomeBaseInfoIosAppLinksDto(): HomeBaseInfoIosAppLinksDto =
    HomeBaseInfoIosAppLinksDto(
        appStore = this.appStore,
    )

internal fun HomeBaseInfoWebLinksDto.toHomeBaseInfoWebLinks(): HomeBaseInfoWebLinks = HomeBaseInfoWebLinks(
    direct = this.direct,
)

internal fun HomeBaseInfoWebLinks.toHomeBaseInfoWebLinksDto(): HomeBaseInfoWebLinksDto = HomeBaseInfoWebLinksDto(
    direct = this.direct,
)

internal fun HomeBaseInfoDesktopAppLinksDto.toHomeBaseInfoDesktopAppLinks(): HomeBaseInfoDesktopAppLinks =
    HomeBaseInfoDesktopAppLinks(
        direct = this.direct,
    )

internal fun HomeBaseInfoDesktopAppLinks.toHomeBaseInfoDesktopAppLinksDto(): HomeBaseInfoDesktopAppLinksDto =
    HomeBaseInfoDesktopAppLinksDto(
        direct = this.direct,
    )
package codes.chriskeenan.home.server.backend.feature.home.api.route

import codes.chriskeenan.home.server.backend.core.data.HostProvider
import codes.chriskeenan.home.server.backend.core.data.ServerAppInfoProvider
import codes.chriskeenan.home.server.backend.core.api.model.respondApiSuccess
import codes.chriskeenan.home.server.backend.feature.home.domain.model.HomeBaseAuthInfo
import codes.chriskeenan.home.server.backend.feature.home.domain.model.HomeBaseAuthMethod
import codes.chriskeenan.home.server.backend.feature.home.domain.model.HomeBaseInfo
import codes.chriskeenan.home.server.backend.feature.home.domain.model.AppLinks
import codes.chriskeenan.home.server.backend.feature.home.domain.model.HomeBaseOAuthLinks
import codes.chriskeenan.home.server.backend.core.route.RouteProvider
import codes.chriskeenan.home.server.backend.feature.home.domain.model.AppLink
import codes.chriskeenan.home.server.backend.feature.home.domain.model.AppLinkType
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import me.tatarka.inject.annotations.Inject

internal class HomeBaseHomeInfoRoute @Inject internal constructor(
    private val hostProvider: HostProvider,
    private val serverAppInfoProvider: ServerAppInfoProvider,
) : RouteProvider {

    override fun Route.invoke() {
        get("/info") {
            val host = hostProvider.get().toString()
            val info = HomeBaseInfo(
                protocol = "homebase",
                version = serverAppInfoProvider.version,
                host = host,
                base = if (host.startsWith("http")) host else "https://$host",
                appLinks = AppLinks(
                    android = listOf(
                        AppLink(
                            uri = "https://play.google.com/store/apps/details?id=${serverAppInfoProvider.id}&hl=en_US",
                            type = AppLinkType.GOOGLE_PLAY,
                            name = "Google Play",
                        )
                    ),
                ),
                name = serverAppInfoProvider.name,
                description = serverAppInfoProvider.description,
                features = listOf(),
                auth = HomeBaseAuthInfo(
                    methods = listOf(
                        HomeBaseAuthMethod.OAUTH,
                        HomeBaseAuthMethod.PASSKEY,
                        HomeBaseAuthMethod.MAGIC_LINK_EMAIL,
                    ),
                    links = listOf(
                        HomeBaseOAuthLinks(
                            configurationUri = "https://homebase.codes/.well-known/openid-configuration",
                            authUri = "https://homebase.codes/app/auth",
                        ),
                    ),
                )
            )

            call.respondApiSuccess(info)
        }
    }
}
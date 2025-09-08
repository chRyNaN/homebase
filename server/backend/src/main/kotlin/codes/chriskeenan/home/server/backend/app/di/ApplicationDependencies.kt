package codes.chriskeenan.home.server.backend.app.di

import codes.chriskeenan.home.server.backend.app.config.AppConfig
import codes.chriskeenan.home.server.backend.core.data.HostProvider
import codes.chriskeenan.home.server.backend.core.data.ServerAppInfoProvider
import codes.chriskeenan.home.server.backend.feature.Feature
import codes.chriskeenan.home.server.backend.core.api.route.AllRoutes
import codes.chriskeenan.home.server.backend.integration.oauth.OAuthService
import codes.chriskeenan.home.server.backend.util.Logger
import io.ktor.client.*
import io.ktor.server.application.Application
import kotlinx.coroutines.CoroutineScope
import kotlin.time.Clock
import kotlinx.serialization.json.Json
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@ApplicationScoped
public interface ApplicationDependencies : Dependencies,
    AutoCloseable {

    public val json: Json
    public val httpClient: HttpClient
    public val clock: kotlinx.datetime.Clock
    public val allRoutes: AllRoutes
    public val logger: Logger
    public val applicationCoroutineScope: CoroutineScope
    public val application: Application
    public val appConfigLoader: AppConfig.Loader
    public val hostProvider: HostProvider
    public val serverAppInfoProvider: ServerAppInfoProvider
    public val featureRegistryProvider: Feature.RegistryProvider
    public val featureRegistry: Feature.Registry
    public val oAuthService: OAuthService

    public override fun close() {}

    public fun interface Factory {
        public fun create(application: Application): ApplicationDependencies
    }

    public companion object
}

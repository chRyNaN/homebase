package codes.chriskeenan.home.server.backend.app.di.dependency

import codes.chriskeenan.home.server.backend.app.config.AppConfig
import codes.chriskeenan.home.server.backend.app.di.scope.BackendApplicationScoped
import codes.chriskeenan.home.server.backend.core.data.HostProvider
import codes.chriskeenan.home.server.backend.core.data.ServerAppInfoProvider
import codes.chriskeenan.home.server.backend.feature.BackendFeature
import codes.chriskeenan.home.server.backend.core.api.route.AllRoutes
import codes.chriskeenan.home.server.backend.core.data.db.driver.SqlDriverManager
import codes.chriskeenan.home.server.backend.core.data.db.driver.SqlDriverProvider
import codes.chriskeenan.home.server.backend.integration.oauth.OAuthService
import codes.chriskeenan.home.shared.port.telemetry.Logger
import io.ktor.client.*
import io.ktor.server.application.Application
import kotlinx.coroutines.CoroutineScope
import kotlin.time.Clock
import kotlinx.serialization.json.Json
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@BackendApplicationScoped
public interface BackendApplicationDependencies : BackendDependencies {

    public val json: Json
    public val httpClient: HttpClient
    public val clock: Clock
    public val allRoutes: AllRoutes
    public val logger: Logger
    public val applicationCoroutineScope: CoroutineScope
    public val application: Application
    public val appConfigLoader: AppConfig.Loader
    public val hostProvider: HostProvider
    public val serverAppInfoProvider: ServerAppInfoProvider
    public val featureRegistryProvider: BackendFeature.RegistryProvider
    public val featureRegistry: BackendFeature.Registry
    public val oAuthService: OAuthService
    public val sqlDriverManager: SqlDriverManager
    public val sqlDriverProvider: SqlDriverProvider

    public companion object
}
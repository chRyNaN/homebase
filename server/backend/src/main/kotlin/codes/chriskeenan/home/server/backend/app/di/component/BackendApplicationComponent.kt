package codes.chriskeenan.home.server.backend.app.di.component

import codes.chriskeenan.home.server.backend.app.config.AppConfig
import codes.chriskeenan.home.server.backend.app.config.DefaultAppConfigLoader
import codes.chriskeenan.home.server.backend.app.di.dependency.BackendApplicationDependencies
import codes.chriskeenan.home.server.backend.app.di.scope.BackendApplicationScoped
import codes.chriskeenan.home.server.backend.core.data.DefaultHostProvider
import codes.chriskeenan.home.server.backend.core.data.DefaultServerAppInfoProvider
import codes.chriskeenan.home.server.backend.core.data.HostProvider
import codes.chriskeenan.home.server.backend.core.data.ServerAppInfoProvider
import codes.chriskeenan.home.server.backend.feature.DefaultBackendFeatureRegistry
import codes.chriskeenan.home.server.backend.feature.DefaultBackendFeatureRegistryProvider
import codes.chriskeenan.home.server.backend.feature.BackendFeature
import codes.chriskeenan.home.server.backend.core.api.route.AllRoutes
import codes.chriskeenan.home.server.backend.core.data.db.driver.DefaultSqlDriverManager
import codes.chriskeenan.home.server.backend.core.data.db.driver.SqlDriverManager
import codes.chriskeenan.home.server.backend.core.data.db.driver.SqlDriverProvider
import codes.chriskeenan.home.server.backend.integration.di.IntegrationDependencies
import codes.chriskeenan.home.shared.adapter.telemetry.server.KtorLogger
import codes.chriskeenan.home.shared.port.telemetry.Logger
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.ApplicationEnvironment
import kotlinx.coroutines.CoroutineScope
import kotlinx.serialization.json.Json
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@Component
@BackendApplicationScoped
internal abstract class BackendApplicationComponent internal constructor(
    override val application: Application,
    @get:Provides internal val coroutineScope: CoroutineScope
) : BaseBackendComponent(),
    BackendApplicationDependencies,
    IntegrationDependencies {

    abstract override val clock: Clock
    abstract override val httpClient: HttpClient
    abstract override val json: Json
    abstract override val allRoutes: AllRoutes
    abstract override val logger: Logger

    @Provides
    @BackendApplicationScoped
    internal fun provideLogger(): Logger = KtorLogger(logger = application.environment.log)

    @Provides
    @BackendApplicationScoped
    internal fun provideClock(): Clock = Clock.System

    @Provides
    @BackendApplicationScoped
    internal fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        //encodeDefaults = true
    }

    @Provides
    @BackendApplicationScoped
    internal fun provideHttpClient(json: Json): HttpClient =
        HttpClient {
            install(ContentNegotiation) {
                json(json)
            }
        }

    @Provides
    @BackendApplicationScoped
    internal fun provideApplication(): Application = application

    @Provides
    @BackendApplicationScoped
    internal fun provideApplicationEnvironment(): ApplicationEnvironment = application.environment

    @Provides
    @BackendApplicationScoped
    internal fun provideAppConfigLoader(loader: DefaultAppConfigLoader): AppConfig.Loader = loader

    @Provides
    @BackendApplicationScoped
    internal fun provideHostProvider(provider: DefaultHostProvider): HostProvider = provider

    @Provides
    @BackendApplicationScoped
    internal fun provideServerAppInfoProvider(provider: DefaultServerAppInfoProvider): ServerAppInfoProvider = provider

    @Provides
    @BackendApplicationScoped
    internal fun provideFeatureRegistryProvider(provider: DefaultBackendFeatureRegistryProvider): BackendFeature.RegistryProvider =
        provider

    @Provides
    @BackendApplicationScoped
    internal fun provideFeatureRegistry(registry: DefaultBackendFeatureRegistry): BackendFeature.Registry = registry

    @Provides
    @BackendApplicationScoped
    internal fun provideSqlDriverManager(manager: DefaultSqlDriverManager): SqlDriverManager {
        addCloseable(manager)
        return manager
    }

    @Provides
    @BackendApplicationScoped
    internal fun provideSqlDriverProvider(manager: SqlDriverManager): SqlDriverProvider = manager

    companion object
}

internal fun BackendApplicationComponent.Companion.create(
    application: Application,
    coroutineScope: CoroutineScope
): BackendApplicationComponent =
    BackendApplicationComponent::class.create(
        application = application,
        coroutineScope = coroutineScope
    )
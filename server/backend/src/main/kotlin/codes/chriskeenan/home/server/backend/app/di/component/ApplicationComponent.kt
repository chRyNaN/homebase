package codes.chriskeenan.home.server.backend.app.di.component

import codes.chriskeenan.home.server.backend.app.config.AppConfig
import codes.chriskeenan.home.server.backend.app.config.DefaultAppConfigLoader
import codes.chriskeenan.home.server.backend.app.di.dependency.ApplicationDependencies
import codes.chriskeenan.home.server.backend.app.di.scope.ApplicationScoped
import codes.chriskeenan.home.server.backend.core.data.DefaultHostProvider
import codes.chriskeenan.home.server.backend.core.data.DefaultServerAppInfoProvider
import codes.chriskeenan.home.server.backend.core.data.HostProvider
import codes.chriskeenan.home.server.backend.core.data.ServerAppInfoProvider
import codes.chriskeenan.home.server.backend.feature.DefaultFeatureRegistry
import codes.chriskeenan.home.server.backend.feature.DefaultFeatureRegistryProvider
import codes.chriskeenan.home.server.backend.feature.Feature
import codes.chriskeenan.home.server.backend.core.api.route.AllRoutes
import codes.chriskeenan.home.server.backend.core.data.db.driver.DefaultSqlDriverManager
import codes.chriskeenan.home.server.backend.core.data.db.driver.SqlDriverManager
import codes.chriskeenan.home.server.backend.core.data.db.driver.SqlDriverProvider
import codes.chriskeenan.home.server.backend.feature.authorization.domain.repository.NamespaceRegistry
import codes.chriskeenan.home.server.backend.feature.authorization.domain.repository.RelationTupleRepository
import codes.chriskeenan.home.server.backend.feature.authorization.domain.service.AuthorizationService
import codes.chriskeenan.home.server.backend.feature.authorization.domain.service.LocalAuthorizationService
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
@ApplicationScoped
internal abstract class ApplicationComponent internal constructor(
    override val application: Application,
    @get:Provides internal val coroutineScope: CoroutineScope
) : BaseComponent(),
    ApplicationDependencies,
    IntegrationDependencies {

    abstract override val clock: Clock
    abstract override val httpClient: HttpClient
    abstract override val json: Json
    abstract override val allRoutes: AllRoutes
    abstract override val logger: Logger

    @Provides
    @ApplicationScoped
    internal fun provideLogger(): Logger = KtorLogger(logger = application.environment.log)

    @Provides
    @ApplicationScoped
    internal fun provideClock(): Clock = Clock.System

    @Provides
    @ApplicationScoped
    internal fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        //encodeDefaults = true
    }

    @Provides
    @ApplicationScoped
    internal fun provideHttpClient(json: Json): HttpClient =
        HttpClient {
            install(ContentNegotiation) {
                json(json)
            }
        }

    @Provides
    @ApplicationScoped
    internal fun provideApplication(): Application = application

    @Provides
    @ApplicationScoped
    internal fun provideApplicationEnvironment(): ApplicationEnvironment = application.environment

    @Provides
    @ApplicationScoped
    internal fun provideAppConfigLoader(loader: DefaultAppConfigLoader): AppConfig.Loader = loader

    @Provides
    @ApplicationScoped
    internal fun provideHostProvider(provider: DefaultHostProvider): HostProvider = provider

    @Provides
    @ApplicationScoped
    internal fun provideServerAppInfoProvider(provider: DefaultServerAppInfoProvider): ServerAppInfoProvider = provider

    @Provides
    @ApplicationScoped
    internal fun provideFeatureRegistryProvider(provider: DefaultFeatureRegistryProvider): Feature.RegistryProvider =
        provider

    @Provides
    @ApplicationScoped
    internal fun provideFeatureRegistry(registry: DefaultFeatureRegistry): Feature.Registry = registry

    @Provides
    @ApplicationScoped
    internal fun provideSqlDriverManager(manager: DefaultSqlDriverManager): SqlDriverManager {
        addCloseable(manager)
        return manager
    }

    @Provides
    @ApplicationScoped
    internal fun provideSqlDriverProvider(manager: SqlDriverManager): SqlDriverProvider = manager

    @Provides
    @ApplicationScoped
    internal fun provideAuthorizationService(
        tupleRepository: RelationTupleRepository,
        namespaceRegistry: NamespaceRegistry,
    ): AuthorizationService = LocalAuthorizationService(
        tuples = tupleRepository,
        namespaces = namespaceRegistry,
    )

    companion object
}

internal fun ApplicationComponent.Companion.create(
    application: Application,
    coroutineScope: CoroutineScope
): ApplicationComponent =
    ApplicationComponent::class.create(
        application = application,
        coroutineScope = coroutineScope
    )
package codes.chriskeenan.home.app.server.di

import codes.chriskeenan.home.app.server.route.AllRoutes
import codes.chriskeenan.home.app.server.util.KtorLogger
import codes.chriskeenan.home.app.server.util.Logger
import io.ktor.client.HttpClient
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.ApplicationEnvironment
import kotlinx.coroutines.CoroutineScope
import kotlinx.datetime.Clock
import kotlinx.serialization.json.Json
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
@Singleton
internal abstract class ApplicationComponent internal constructor(
    private val application: Application,
    @get:Provides internal val coroutineScope: CoroutineScope
) : ApplicationDependencies {

    abstract override val clock: Clock
    abstract override val httpClient: HttpClient
    abstract override val json: Json
    abstract override val allRoutes: AllRoutes
    abstract override val logger: Logger

    @Provides
    @Singleton
    internal fun provideLogger(): Logger = KtorLogger(logger = application.environment.log)

    @Provides
    @Singleton
    internal fun provideClock(): Clock = Clock.System

    @Provides
    @Singleton
    internal fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        //encodeDefaults = true
    }

    @Provides
    @Singleton
    internal fun provideHttpClient(json: Json): HttpClient =
        HttpClient {
            install(io.ktor.client.plugins.contentnegotiation.ContentNegotiation) {
                json(json)
            }
        }

    @Provides
    @Singleton
    internal fun provideApplication(): Application = application

    @Provides
    @Singleton
    internal fun provideApplicationEnvironment(): ApplicationEnvironment = application.environment

    companion object
}

internal fun ApplicationDependencies.Companion.create(
    application: Application,
    coroutineScope: CoroutineScope
): ApplicationComponent =
    ApplicationComponent::class.create(
        application = application,
        coroutineScope = coroutineScope
    )

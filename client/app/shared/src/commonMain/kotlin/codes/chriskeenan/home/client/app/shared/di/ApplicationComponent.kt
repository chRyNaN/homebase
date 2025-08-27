package codes.chriskeenan.home.client.app.shared.di

import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import codes.chriskeenan.home.client.app.shared.analytics.AnalyticsRecorder
import codes.chriskeenan.home.client.app.shared.analytics.LoggerAnalyticsRecorder
import codes.chriskeenan.home.client.app.shared.core.data.network.AuthorizationTokenProvider
import codes.chriskeenan.home.client.app.shared.core.data.network.plugin.AuthorizationToken
import codes.chriskeenan.home.client.app.shared.core.data.network.DefaultHostProvider
import codes.chriskeenan.home.client.app.shared.util.HomeImageLoaderFactory
import codes.chriskeenan.home.client.app.shared.core.data.network.HostProvider
import codes.chriskeenan.home.client.app.shared.core.data.network.plugin.DYNAMIC_BASE_URL
import codes.chriskeenan.home.client.app.shared.core.data.network.plugin.DynamicHost
import codes.chriskeenan.home.client.app.shared.util.Logger
import codes.chriskeenan.home.client.app.shared.util.info
import coil3.SingletonImageLoader
import com.mooncloak.kodetools.storagex.keyvalue.MutableKeyValueStorage
import com.mooncloak.kodetools.storagex.keyvalue.settings.SettingsKeyValueStorage
import com.russhwolf.settings.Settings
import de.jensklingenberg.ktorfit.Ktorfit
import de.jensklingenberg.ktorfit.converter.FlowConverterFactory
import de.jensklingenberg.ktorfit.converter.ResponseConverterFactory
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.EmptySerializersModule
import kotlinx.serialization.modules.SerializersModule
import me.tatarka.inject.annotations.Provides
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@ApplicationScoped
public abstract class ApplicationComponent public constructor() : ApplicationDependencies {

    @Provides
    @ApplicationScoped
    public fun provideSerializersModule(): SerializersModule = EmptySerializersModule()

    @Provides
    @ApplicationScoped
    public fun provideJson(serializersModule: SerializersModule): Json = Json {
        ignoreUnknownKeys = true
        this.serializersModule = serializersModule
    }

    @Provides
    @ApplicationScoped
    public fun provideHttpClient(
        json: Json,
        authorizationTokenProvider: AuthorizationTokenProvider,
        hostProvider: HostProvider,
    ): HttpClient = HttpClient {
        // Installs support for content negotiation with the server. This allows us to submit and
        // receive the HTTP requests and responses in a particular format (ex: JSON).
        // https://ktor.io/docs/client-serialization.html
        install(ContentNegotiation) {
            json(json)
        }

        // Installs an HTTP cache. Currently, only an in-memory cache is supported. This makes the
        // same HTTP requests respond with the cached data instead of requiring to make the call
        // again, resulting in a performance boost.
        // https://ktor.io/docs/client-caching.html
        // FIXME: Re-enable HTTP Cache: install(HttpCache)
        // The HTTP Cache is causing issues, specifically the following error on load from the cache:
        // `java.lang.IllegalStateException: No instance for key AttributeKey: CallLogger`
        // It incorrectly points to the `CallLogger` component, even though it is in fact the HttpCache.
        // Re-enable when you figure out how to fix this. Note, the call that always seems to fail is the call to load
        // all the contributors.

        // Installs logging for HTTP requests and responses. These are only logged during
        // development because our logger (LogPile) only logs when in "debug" mode. Seeing these
        // logs helps us determine issues within the application (like why an API request failed).
        // https://ktor.io/docs/client-logging.html#configure_plugin
        install(Logging) {
            logger = object : io.ktor.client.plugins.logging.Logger {

                override fun log(message: String) {
                    Logger.info(message)
                }
            }

            level = LogLevel.ALL

            // Remove the Authorization header value from being logged even in development.
            // https://ktor.io/docs/client-logging.html#configure_plugin
            sanitizeHeader { header ->
                header == HttpHeaders.Authorization
            }
        }

        install(DynamicHost) {
            provider = hostProvider
        }

        install(AuthorizationToken) {
            provider = authorizationTokenProvider
        }
    }

    @Provides
    @ApplicationScoped
    public fun provideHostProvider(defaultHostProvider: DefaultHostProvider): HostProvider =
        defaultHostProvider

    @Provides
    @ApplicationScoped
    public fun provideKtorfit(): Ktorfit =
        Ktorfit.Builder()
            .httpClient(httpClient)
            .baseUrl(DYNAMIC_BASE_URL)
            .converterFactories(
                FlowConverterFactory(),
                ResponseConverterFactory()
            )
            .build()

    @OptIn(ExperimentalTime::class)
    @Provides
    @ApplicationScoped
    public fun provideClock(): Clock = Clock.System

    @Provides
    @ApplicationScoped
    public fun provideLogger(): Logger = Logger

    @Provides
    @ApplicationScoped
    public fun provideAnalyticsRecorder(
        logger: Logger,
        json: Json,
    ): AnalyticsRecorder = LoggerAnalyticsRecorder(
        logger = logger,
        json = json
    )

    @Provides
    @ApplicationScoped
    public fun provideImageLoaderFactory(
        factory: HomeImageLoaderFactory
    ): SingletonImageLoader.Factory = factory

    @Provides
    @ApplicationScoped
    public fun provideSettings(): Settings = Settings()

    @Provides
    @ApplicationScoped
    public fun provideKeyValuesStorage(
        settings: Settings,
        serializersModule: SerializersModule,
    ): MutableKeyValueStorage<String> =
        SettingsKeyValueStorage(
            settings = settings,
            serializersModule = serializersModule
        )

    public companion object
}

/**
 * Provides access to the [ApplicationComponent] from [Composable] functions.
 */
public val LocalApplicationComponent: ProvidableCompositionLocal<ApplicationComponent> =
    staticCompositionLocalOf { error("No ApplicationComponent was provided.") }
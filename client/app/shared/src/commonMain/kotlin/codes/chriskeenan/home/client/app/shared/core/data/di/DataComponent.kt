package codes.chriskeenan.home.client.app.shared.core.data.di

import codes.chriskeenan.home.client.app.shared.core.data.network.AuthorizationTokenProvider
import codes.chriskeenan.home.client.app.shared.core.data.network.DefaultAuthorizationTokenProvider
import codes.chriskeenan.home.client.app.shared.core.data.network.DefaultHostProvider
import codes.chriskeenan.home.client.app.shared.core.data.network.HostProvider
import codes.chriskeenan.home.client.app.shared.core.data.network.plugin.AuthorizationToken
import codes.chriskeenan.home.client.app.shared.core.data.network.plugin.DYNAMIC_BASE_URL
import codes.chriskeenan.home.client.app.shared.core.data.network.plugin.DynamicHost
import codes.chriskeenan.home.shared.port.storage.store.DataStore
import codes.chriskeenan.home.shared.port.telemetry.info
import codes.chriskeenan.home.shared.adapter.storage.datastore.settings.SettingsDataStore
import codes.chriskeenan.home.shared.port.telemetry.Logger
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
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@DataScoped
@Component
public abstract class DataComponent : DataDependencies {

    @Provides
    @DataScoped
    public fun provideSerializersModule(): SerializersModule = EmptySerializersModule()

    @Provides
    @DataScoped
    public fun provideJson(serializersModule: SerializersModule): Json = Json {
        ignoreUnknownKeys = true
        this.serializersModule = serializersModule
    }

    @Provides
    @DataScoped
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
    @DataScoped
    public fun provideHostProvider(default: DefaultHostProvider): HostProvider = default

    @Provides
    @DataScoped
    public fun provideAuthorizationTokenProvider(default: DefaultAuthorizationTokenProvider): AuthorizationTokenProvider =
        default

    @Provides
    @DataScoped
    public fun provideKtorfit(): Ktorfit =
        Ktorfit.Builder()
            .httpClient(httpClient)
            .baseUrl(DYNAMIC_BASE_URL)
            .converterFactories(
                FlowConverterFactory(),
                ResponseConverterFactory()
            )
            .build()

    @Provides
    @DataScoped
    public fun provideSettings(): Settings = Settings()

    @Provides
    @DataScoped
    public fun provideKeyValuesStorage(
        settings: Settings,
        serializersModule: SerializersModule,
    ): MutableKeyValueStorage<String> =
        SettingsKeyValueStorage(
            settings = settings,
            serializersModule = serializersModule
        )

    @Provides
    @DataScoped
    public fun provideDataStore(
        settings: Settings
    ): DataStore = SettingsDataStore(settings)

    public companion object
}

public expect fun DataComponent.Companion.create(): DataComponent
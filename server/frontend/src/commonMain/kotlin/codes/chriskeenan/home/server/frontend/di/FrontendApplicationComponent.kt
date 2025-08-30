package codes.chriskeenan.home.server.frontend.di

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.UriHandler
import de.jensklingenberg.ktorfit.Ktorfit
import de.jensklingenberg.ktorfit.converter.FlowConverterFactory
import de.jensklingenberg.ktorfit.converter.ResponseConverterFactory
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CoroutineScope
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.EmptySerializersModule
import kotlinx.serialization.modules.SerializersModule
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@Component
@FrontendApplicationScoped
public abstract class FrontendApplicationComponent public constructor(
    @get:Provides override val uriHandler: UriHandler,
    @get:Provides override val coroutineScope: CoroutineScope,
) : FrontendApplicationDependencies {

    @OptIn(ExperimentalTime::class)
    @Provides
    @FrontendApplicationScoped
    public fun provideClock(): Clock = Clock.System

    @Provides
    @FrontendApplicationScoped
    public fun provideSerializersModule(): SerializersModule = EmptySerializersModule()

    @Provides
    @FrontendApplicationScoped
    public fun provideJson(serializersModule: SerializersModule): Json =
        Json {
            this.serializersModule = serializersModule
        }

    @Provides
    @FrontendApplicationScoped
    public fun provideHttpClient(json: Json): HttpClient = HttpClient {
        install(ContentNegotiation) {
            json(json)
        }
    }

    @Provides
    @FrontendApplicationScoped
    public fun provideKtorfit(): Ktorfit =
        Ktorfit.Builder()
            .httpClient(httpClient)
            .baseUrl("") // FIXME
            .converterFactories(
                FlowConverterFactory(),
                ResponseConverterFactory()
            )
            .build()

    public companion object
}

public expect fun FrontendApplicationComponent.Companion.create(
    uriHandler: UriHandler,
    coroutineScope: CoroutineScope,
): FrontendApplicationComponent

/**
 * Provides access to the [FrontendApplicationComponent] from [Composable] functions.
 */
public val LocalFrontendApplicationComponent: ProvidableCompositionLocal<FrontendApplicationComponent> =
    staticCompositionLocalOf { error("No FrontendApplicationComponent was provided.") }
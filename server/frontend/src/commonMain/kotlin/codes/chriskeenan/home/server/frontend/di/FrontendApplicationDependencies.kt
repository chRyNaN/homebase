package codes.chriskeenan.home.server.frontend.di

import androidx.compose.ui.platform.UriHandler
import de.jensklingenberg.ktorfit.Ktorfit
import io.ktor.client.HttpClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

public interface FrontendApplicationDependencies : FrontendDependencies {

    public val coroutineScope: CoroutineScope
    public val serializersModule: SerializersModule
    public val json: Json
    public val httpClient: HttpClient
    public val ktorfit: Ktorfit

    @OptIn(ExperimentalTime::class)
    public val clock: Clock

    public val uriHandler: UriHandler

    public companion object
}
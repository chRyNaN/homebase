package codes.chriskeenan.home.client.app.shared.core.data.network

import codes.chriskeenan.home.client.app.shared.util.HostProvider
import de.jensklingenberg.ktorfit.Ktorfit
import de.jensklingenberg.ktorfit.converter.FlowConverterFactory
import de.jensklingenberg.ktorfit.converter.ResponseConverterFactory
import io.ktor.client.HttpClient
import me.tatarka.inject.annotations.Inject

public fun interface KtorfitFactory {
    public suspend fun create(): Ktorfit
}

public class DefaultKtorfitFactory @Inject public constructor(
    private val httpClient: HttpClient,
    private val hostProvider: HostProvider
) : KtorfitFactory {

    override suspend fun create(): Ktorfit {
        val host = hostProvider.get().trim()
        val baseUrl = if (host.startsWith("http")) host else "https://$host"

        return Ktorfit.Builder()
            .httpClient(httpClient)
            .baseUrl(baseUrl)
            .converterFactories(
                FlowConverterFactory(),
                ResponseConverterFactory()
            )
            .build()
    }
}
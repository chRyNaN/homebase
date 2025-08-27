package codes.chriskeenan.home.client.app.shared.core.data.network.plugin

import codes.chriskeenan.home.client.app.shared.util.HostProvider
import io.ktor.client.plugins.api.ClientPlugin
import io.ktor.client.plugins.api.createClientPlugin
import io.ktor.http.Url
import io.ktor.http.appendEncodedPathSegments
import io.ktor.http.encodedPath
import io.ktor.http.path

public val DynamicHost: ClientPlugin<DynamicHostConfig> = createClientPlugin("DynamicHost", ::DynamicHostConfig) {
    onRequest { request, _ ->
        val currentUrl = request.url.buildString()

        if (!currentUrl.startsWith(DYNAMIC_BASE_URL)) return@onRequest

        val hostOrUrl = this@createClientPlugin.pluginConfig.hostProvider.get().trim()
        val formattedUrl = Url(if (hostOrUrl.startsWith("http")) hostOrUrl else "https://$hostOrUrl")

        request.url {
            protocol = formattedUrl.protocol
            host = formattedUrl.host
            port = formattedUrl.port

            if (formattedUrl.encodedPath.isNotEmpty() && formattedUrl.encodedPath != "/") {
                val baseSegments = formattedUrl.encodedPath.trim('/')
                    .split('/')
                    .filter { it.isNotEmpty() }
                val existingSegments = encodedPath
                    .trim('/')
                    .split('/')
                    .filter { it.isNotEmpty() }

                appendEncodedPathSegments(baseSegments)
                appendEncodedPathSegments(existingSegments)
            }
        }
    }
}

public class DynamicHostConfig {

    public lateinit var hostProvider: HostProvider
}

public const val DYNAMIC_BASE_URL: String = "http://replace.local"
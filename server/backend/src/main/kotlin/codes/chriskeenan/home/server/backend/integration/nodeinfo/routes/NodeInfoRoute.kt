package codes.chriskeenan.home.server.backend.integration.nodeinfo.routes

import codes.chriskeenan.home.server.backend.core.data.HostProvider
import codes.chriskeenan.home.server.backend.core.data.ServerAppInfoProvider
import codes.chriskeenan.home.server.backend.integration.nodeinfo.data.model.HomeBaseNodeInfoMetadata
import codes.chriskeenan.home.server.backend.integration.nodeinfo.data.model.HomeBaseNodeInfoMetadataEndpoint
import codes.chriskeenan.home.server.backend.integration.nodeinfo.data.model.NodeInfo
import codes.chriskeenan.home.server.backend.integration.nodeinfo.data.model.NodeInfoLink
import codes.chriskeenan.home.server.backend.integration.nodeinfo.data.model.NodeInfoLinks
import codes.chriskeenan.home.server.backend.integration.nodeinfo.data.model.Services
import codes.chriskeenan.home.server.backend.integration.nodeinfo.data.model.Software
import codes.chriskeenan.home.server.backend.core.route.RouteProvider
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import kotlinx.serialization.json.Json
import me.tatarka.inject.annotations.Inject

internal class NodeInfoRoute @Inject internal constructor(
    private val json: Json,
    private val hostProvider: HostProvider,
    private val serverAppInfoProvider: ServerAppInfoProvider,
) : RouteProvider {

    override fun Route.invoke() {
        get("/.well-known/nodeinfo") {
            val host = hostProvider.get().toString()
            val base = if (host.startsWith("http")) {
                host.removeSuffix("/")
            } else {
                "https://${host.removeSuffix("/")}"
            }
            val href = "$base/nodeinfo/2.1"

            call.respond(
                NodeInfoLinks(
                    links = listOf(
                        NodeInfoLink(
                            rel = "http://nodeinfo.diaspora.software/ns/schema/2.1",
                            href = href
                        ),
                    )
                )
            )
        }

        get("/nodeinfo/2.1") {
            val host = hostProvider.get().toString()
            val base = if (host.startsWith("http")) {
                host.removeSuffix("/")
            } else {
                "https://${host.removeSuffix("/")}"
            }

            val nodeInfo = NodeInfo(
                version = "2.1",
                software = Software(
                    name = serverAppInfoProvider.name,
                    version = serverAppInfoProvider.version,
                ),
                protocols = listOf(serverAppInfoProvider.protocol),
                services = Services(
                    inbound = emptyList(),
                    outbound = emptyList()
                ),
                openRegistrations = false,
                usage = null,
                metadata = HomeBaseNodeInfoMetadata(
                    base = base,
                    endpoints = listOf(
                        HomeBaseNodeInfoMetadataEndpoint(
                            name = "info",
                            value = "$base/api/home/info",
                        )
                    ),
                    version = serverAppInfoProvider.version
                )
            )

            call.respond(nodeInfo)
        }
    }
}
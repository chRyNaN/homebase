package codes.chriskeenan.home.app.server.di

import codes.chriskeenan.home.app.server.route.AllRoutes
import codes.chriskeenan.home.app.server.util.Logger
import io.ktor.client.*
import io.ktor.server.sessions.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.datetime.Clock
import kotlinx.serialization.json.Json

public interface ApplicationDependencies {

    public val json: Json
    public val httpClient: HttpClient
    public val clock: Clock
    public val allRoutes: AllRoutes
    public val logger: Logger
    public val applicationCoroutineScope: CoroutineScope

    public companion object
}

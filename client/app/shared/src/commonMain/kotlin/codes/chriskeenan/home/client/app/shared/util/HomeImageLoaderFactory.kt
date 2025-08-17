package codes.chriskeenan.home.client.app.shared.util

import coil3.ImageLoader
import coil3.PlatformContext
import coil3.SingletonImageLoader
import coil3.serviceLoaderEnabled
import coil3.util.Logger
import io.ktor.client.HttpClient
import me.tatarka.inject.annotations.Inject

public class HomeImageLoaderFactory @Inject public constructor(
    private val httpClient: HttpClient
) : SingletonImageLoader.Factory {

    override fun newImageLoader(context: PlatformContext): ImageLoader =
        ImageLoader.Builder(context)
            .serviceLoaderEnabled(false)
            .logger(object : Logger {

                override var minLevel: Logger.Level = Logger.Level.Info

                override fun log(
                    tag: String,
                    level: Logger.Level,
                    message: String?,
                    throwable: Throwable?
                ) {
                    when (level) {
                        Logger.Level.Verbose -> codes.chriskeenan.home.client.app.shared.util.Logger.verbose(
                            message = message ?: "",
                            cause = throwable,
                            tag = tag
                        )

                        Logger.Level.Debug -> codes.chriskeenan.home.client.app.shared.util.Logger.debug(
                            message = message ?: "",
                            cause = throwable,
                            tag = tag
                        )

                        Logger.Level.Info -> codes.chriskeenan.home.client.app.shared.util.Logger.info(
                            message = message ?: "",
                            cause = throwable,
                            tag = tag
                        )

                        Logger.Level.Warn -> codes.chriskeenan.home.client.app.shared.util.Logger.warning(
                            message = message ?: "",
                            cause = throwable,
                            tag = tag
                        )

                        Logger.Level.Error -> codes.chriskeenan.home.client.app.shared.util.Logger.error(
                            message = message ?: "",
                            cause = throwable,
                            tag = tag
                        )
                    }
                }
            })
            .build()
}
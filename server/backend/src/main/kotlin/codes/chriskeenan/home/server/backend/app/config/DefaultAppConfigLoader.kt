package codes.chriskeenan.home.server.backend.app.config

import com.sksamuel.hoplite.ConfigLoaderBuilder
import com.sksamuel.hoplite.addFileSource
import com.sksamuel.hoplite.addResourceSource
import com.sksamuel.hoplite.datetime.InstantDecoder
import com.sksamuel.hoplite.datetime.LocalDateDecoder
import com.sksamuel.hoplite.datetime.LocalDateTimeDecoder
import com.sksamuel.hoplite.sources.EnvironmentVariablesPropertySource
import com.sksamuel.hoplite.sources.SystemPropertiesPropertySource
import com.sksamuel.hoplite.sources.UserSettingsPropertySource
import com.sksamuel.hoplite.sources.XdgConfigPropertySource
import me.tatarka.inject.annotations.Inject

internal class DefaultAppConfigLoader @Inject internal constructor() : AppConfig.Loader {
    override fun load(): AppConfig {
        val loader = ConfigLoaderBuilder.default()
            // Base config from classpath (e.g., in src/main/resources)
            .addResourceSource("/application.yaml")
            // Optional: allow an external file to override classpath config
            .addFileSource("/etc/homebase/application.yaml", optional = true)
            .addFileSource("/etc/homebase/application.yml", optional = true)
            .addFileSource("/etc/homebase/application.json", optional = true)
            .addFileSource("/etc/homebase/application.properties", optional = true)
            // Environment variables (e.g., DATABASE_USERNAME=override)
            .addSource(
                EnvironmentVariablesPropertySource(
                    useUnderscoresAsSeparator = true,
                    allowUppercaseNames = true,
                )
            )
            // System properties (e.g., -Ddatabase.username=override)
            .addSource(SystemPropertiesPropertySource)
            .addSource(UserSettingsPropertySource)
            .addSource(XdgConfigPropertySource)
            .addDecoder(InstantDecoder())
            .addDecoder(LocalDateDecoder())
            .addDecoder(LocalDateTimeDecoder())
            .build()

        return loader.loadConfigOrThrow<AppConfig>()
    }
}
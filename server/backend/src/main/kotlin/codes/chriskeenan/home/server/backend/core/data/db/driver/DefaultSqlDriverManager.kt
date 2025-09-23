package codes.chriskeenan.home.server.backend.core.data.db.driver

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.asJdbcDriver
import codes.chriskeenan.home.server.backend.app.config.AppConfig
import codes.chriskeenan.home.server.backend.app.config.DatabaseConfig
import codes.chriskeenan.home.server.backend.app.di.scope.BackendApplicationScoped
import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import me.tatarka.inject.annotations.Inject
import org.postgresql.Driver
import javax.sql.DataSource
import kotlin.apply

@BackendApplicationScoped
internal class DefaultSqlDriverManager @Inject internal constructor(
    private val appConfigLoader: AppConfig.Loader,
) : SqlDriverManager {

    private var sqlDriver: SqlDriver? = null

    override fun get(): SqlDriver {
        sqlDriver?.let { return it }

        val driver = getFreshSqlDriver()

        sqlDriver = driver

        return driver
    }

    override fun close() {
        sqlDriver?.close()
        sqlDriver = null
    }

    private fun getFreshSqlDriver(): SqlDriver {
        val dataSource = appConfigLoader.load().database.toDataSource()
        val driver = dataSource.asJdbcDriver()
        return driver
    }

    private fun DatabaseConfig.toDataSource(): DataSource {
        val databaseConfig = this
        val hikariConfig = HikariConfig().apply {
            jdbcUrl = databaseConfig.url
            driverClassName = Driver::class.java.getName()
            username = databaseConfig.username
            password = databaseConfig.password?.value
            maximumPoolSize = 5 // Adjust pool size as needed
            leakDetectionThreshold = 2000
        }

        return HikariDataSource(hikariConfig)
    }
}
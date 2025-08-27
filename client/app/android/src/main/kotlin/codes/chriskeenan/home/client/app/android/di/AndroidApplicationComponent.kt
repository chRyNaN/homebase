package codes.chriskeenan.home.client.app.android.di

import codes.chriskeenan.home.client.app.shared.core.data.di.DataDependencies
import codes.chriskeenan.home.client.app.shared.di.ApplicationComponent
import codes.chriskeenan.home.client.app.shared.di.ApplicationScoped
import codes.chriskeenan.home.client.app.shared.notification.NotificationManager
import codes.chriskeenan.home.client.app.shared.notification.invoke
import codes.chriskeenan.home.client.app.shared.util.ApplicationContext
import codes.chriskeenan.home.client.app.shared.util.ApplicationCoroutineScope
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
@ApplicationScoped
internal abstract class AndroidApplicationComponent internal constructor(
    @Component internal val dataDependencies: DataDependencies,
    @get:Provides override val applicationContext: ApplicationContext,
    @get:Provides override val applicationCoroutineScope: ApplicationCoroutineScope,
) : ApplicationComponent() {

    @Provides
    @ApplicationScoped
    internal fun provideNotificationManager(): NotificationManager =
        NotificationManager(applicationContext)
}

internal fun ApplicationComponent.Companion.create(
    dataDependencies: DataDependencies,
    applicationContext: ApplicationContext,
    applicationCoroutineScope: ApplicationCoroutineScope
): AndroidApplicationComponent = AndroidApplicationComponent::class.create(
    dataDependencies = dataDependencies,
    applicationContext = applicationContext,
    applicationCoroutineScope = applicationCoroutineScope,
)
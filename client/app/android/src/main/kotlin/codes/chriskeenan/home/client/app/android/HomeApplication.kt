package codes.chriskeenan.home.client.app.android

import android.app.Application
import android.content.Context
import codes.chriskeenan.home.client.app.android.di.create
import codes.chriskeenan.home.client.app.shared.core.data.di.create
import codes.chriskeenan.home.client.app.shared.core.data.di.DataComponent
import codes.chriskeenan.home.client.app.shared.di.ApplicationComponent
import coil3.ImageLoader
import coil3.SingletonImageLoader
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.MainScope

public class HomeApplication : Application(),
    SingletonImageLoader.Factory {

    internal lateinit var applicationComponent: ApplicationComponent

    private val coroutineScope: CoroutineScope = MainScope()

    override fun onCreate() {
        super.onCreate()

        applicationComponent = ApplicationComponent.create(
            dataDependencies = DataComponent.create(),
            applicationContext = this,
            applicationCoroutineScope = coroutineScope,
        )
    }

    override fun newImageLoader(context: Context): ImageLoader =
        applicationComponent.imageLoaderFactory.newImageLoader(context)
}
package codes.chriskeenan.home.client.library.media.controller

import android.app.Activity
import android.view.View
import android.view.Window
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import codes.chriskeenan.home.client.library.media.model.FullscreenMode
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

internal class AndroidFullscreenController internal constructor(
    activity: Activity?,
    private val mutex: Mutex = Mutex(locked = false),
    private val dispatcher: CoroutineDispatcher = Dispatchers.Main,
) : FullscreenController,
    AutoCloseable {

    private var window: Window? = null
    private var windowInsetController: WindowInsetsControllerCompat? = null

    init {
        window = activity?.window
        windowInsetController = activity?.let { activity ->
            WindowCompat.getInsetsController(activity.window, activity.window.decorView)
        }
    }

    override val fullscreenMode: StateFlow<FullscreenMode>
        get() = mutableFullscreenMode

    private val mutableFullscreenMode = MutableStateFlow(
        FullscreenMode(
            isSupported = activity != null,
            isActive = isInFullscreenMode()
        )
    )

    override suspend fun enterFullscreen() {
        mutex.withLock {
            withContext(dispatcher) {
                windowInsetController?.let { controller ->
                    controller.hide(WindowInsetsCompat.Type.systemBars())
                    controller.systemBarsBehavior =
                        WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                    mutableFullscreenMode.value = fullscreenMode.value.copy(
                        isActive = true
                    )
                }
            }
        }
    }

    override suspend fun exitFullscreen() {
        mutex.withLock {
            withContext(dispatcher) {
                windowInsetController?.let { controller ->
                    controller.show(WindowInsetsCompat.Type.systemBars())
                    controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_DEFAULT
                    mutableFullscreenMode.value = fullscreenMode.value.copy(
                        isActive = false
                    )
                }
            }
        }
    }

    override fun close() {
        windowInsetController = null
        window = null
    }

    @Suppress("DEPRECATION")
    private fun isInFullscreenMode(): Boolean =
        window?.let { window ->
            (window.decorView.systemUiVisibility and View.SYSTEM_UI_FLAG_IMMERSIVE) == View.SYSTEM_UI_FLAG_IMMERSIVE
        } ?: false
}
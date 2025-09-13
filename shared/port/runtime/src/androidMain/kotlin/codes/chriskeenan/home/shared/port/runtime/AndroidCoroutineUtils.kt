package codes.chriskeenan.home.shared.port.runtime

import kotlinx.coroutines.Dispatchers

public actual val Dispatchers.PlatformIO: kotlinx.coroutines.CoroutineDispatcher
    get() = IO
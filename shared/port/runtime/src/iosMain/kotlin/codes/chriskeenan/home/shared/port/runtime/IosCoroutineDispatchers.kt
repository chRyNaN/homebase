package codes.chriskeenan.home.shared.port.runtime

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

public actual val Dispatchers.PlatformIO: CoroutineDispatcher
    get() = Dispatchers.Default
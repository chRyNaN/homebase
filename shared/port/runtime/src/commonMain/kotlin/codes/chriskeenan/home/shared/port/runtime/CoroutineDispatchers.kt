package codes.chriskeenan.home.shared.port.runtime

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

public interface CoroutineDispatchers {

    public val default: CoroutineDispatcher
    public val main: CoroutineDispatcher
    public val unconfined: CoroutineDispatcher
    public val io: CoroutineDispatcher

    public companion object
}

public val CoroutineDispatchers.Companion.Default: CoroutineDispatchers
    get() = DefaultCoroutineDispatchers

internal object DefaultCoroutineDispatchers : CoroutineDispatchers {

    override val default: CoroutineDispatcher
        get() = Dispatchers.Default

    override val main: CoroutineDispatcher
        get() = Dispatchers.Main

    override val unconfined: CoroutineDispatcher
        get() = Dispatchers.Unconfined

    override val io: CoroutineDispatcher
        get() = Dispatchers.PlatformIO
}
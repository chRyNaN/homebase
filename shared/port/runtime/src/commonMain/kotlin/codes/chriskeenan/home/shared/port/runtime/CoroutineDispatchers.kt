package codes.chriskeenan.home.shared.port.runtime

import kotlinx.coroutines.CoroutineDispatcher

public interface CoroutineDispatchers {

    public val default: CoroutineDispatcher
    public val main: CoroutineDispatcher
    public val unconfined: CoroutineDispatcher
    public val io: CoroutineDispatcher

    public companion object
}
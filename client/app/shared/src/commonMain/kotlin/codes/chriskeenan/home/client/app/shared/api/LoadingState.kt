package codes.chriskeenan.home.client.app.shared.api

public sealed class LoadingState<out T> {
    public data class Progress public constructor(
        public val value: Float? = null
    ) : LoadingState<Nothing>()

    public data class Success<T> public constructor(
        public val value: T
    ) : LoadingState<T>()

    public data class Failure public constructor(
        public val error: Throwable? = null
    ) : LoadingState<Nothing>()
}
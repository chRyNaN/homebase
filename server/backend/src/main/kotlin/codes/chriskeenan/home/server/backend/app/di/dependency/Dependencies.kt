package codes.chriskeenan.home.server.backend.app.di.dependency

public interface Dependencies : AutoCloseable {

    public override fun close() {}

    public companion object
}
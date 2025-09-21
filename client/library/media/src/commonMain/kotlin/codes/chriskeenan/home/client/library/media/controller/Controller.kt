package codes.chriskeenan.home.client.library.media.controller

public interface Controller : AutoCloseable {

    override fun close() {}
}
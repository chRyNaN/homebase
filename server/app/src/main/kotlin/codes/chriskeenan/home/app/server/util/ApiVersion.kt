package codes.chriskeenan.home.app.server.util

public enum class ApiVersion(
    public val path: String
) {
    LATEST(path = ""),
    V1(path = "/v1");
}
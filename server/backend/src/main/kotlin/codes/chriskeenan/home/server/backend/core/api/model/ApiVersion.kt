package codes.chriskeenan.home.server.backend.core.api.model

public enum class ApiVersion(
    public val path: String
) {

    LATEST(path = ""),
    V1(path = "/v1");
}
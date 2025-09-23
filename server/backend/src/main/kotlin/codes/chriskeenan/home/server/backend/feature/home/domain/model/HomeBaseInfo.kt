package codes.chriskeenan.home.server.backend.feature.home.domain.model

public data class HomeBaseInfo public constructor(
    public val protocol: String,
    public val version: String,
    public val host: String, // home.example.com
    public val base: String, // https://home.example.com:8080/
    public val appLinks: HomeBaseInfoAppLinks? = null,
    public val name: String,
    public val description: String? = null,
    public val features: List<HomeBaseFeature> = emptyList(),
    public val auth: HomeBaseAuthInfo? = null,
)
package codes.chriskeenan.home.server.backend.feature.home.domain.model

public data class HomeBaseAuthInfo public constructor(
    public val methods: List<HomeBaseAuthMethod> = emptyList(),
    public val links: List<HomeBaseAuthLinks> = emptyList(),
)
package codes.chriskeenan.home.server.backend.feature.home.domain.service

import codes.chriskeenan.home.server.backend.feature.home.domain.model.HomeBaseInfo

public interface HomeInfoService {

    public suspend fun getInfo(): HomeBaseInfo

    public companion object
}
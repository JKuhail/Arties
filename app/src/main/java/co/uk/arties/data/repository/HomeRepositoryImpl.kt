package co.uk.arties.data.repository

import co.uk.arties.data.local.datasource.HomeLocalDataSource
import co.uk.arties.data.remote.api.HomeApi
import co.uk.arties.domain.models.Home
import co.uk.arties.domain.repository.HomeRepository
import co.uk.arties.domain.util.CacheStrategy
import co.uk.arties.data.remote.core.NetworkError
import co.uk.arties.domain.util.Result
import kotlinx.coroutines.flow.Flow

class HomeRepositoryImpl(
    remote: HomeApi,
    private val homeLocal: HomeLocalDataSource
) : BaseRepository<HomeApi, HomeLocalDataSource, Home>(remote, homeLocal), HomeRepository {

    override suspend fun fetchFromRemote(): Result<Home, NetworkError> {
        return remote.getHome()
    }

    override suspend fun fetchFromLocal(): Home? {
        return homeLocal.getHome()
    }

    override suspend fun saveToLocal(data: Home) {
        homeLocal.saveHome(data)
    }

    override suspend fun clearLocal() {
        homeLocal.clearHome()
    }

    override fun getHome(): Flow<Result<Home, NetworkError>> {
        return getData(CacheStrategy.CACHE_FIRST)
    }

    suspend fun isCacheValid(maxAgeMs: Long): Boolean {
        return homeLocal.isCacheValid(maxAgeMs)
    }
}

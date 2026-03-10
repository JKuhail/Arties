package co.uk.arties.data.local.datasource

import co.uk.arties.data.local.database.ArtiesDatabase
import co.uk.arties.data.mappers.HomeMapper
import co.uk.arties.domain.models.Home

class HomeLocalDataSourceImpl(
    private val database: ArtiesDatabase,
    private val mapper: HomeMapper
) : HomeLocalDataSource {

    override suspend fun getHome(): Home? {
        return database.homeDao().getHomeCache()?.let { entity ->
            mapper.entityToDomain(entity)
        }
    }

    override suspend fun saveHome(home: Home) {
        val entity = mapper.domainToEntity(home)
        database.homeDao().insert(entity)
    }

    override suspend fun clearHome() {
        database.homeDao().deleteAll()
    }

    override suspend fun isCacheValid(maxAgeMs: Long): Boolean {
        val cache = database.homeDao().getHomeCache() ?: return false
        val age = System.currentTimeMillis() - cache.cachedAt
        return age < maxAgeMs
    }
}

package co.uk.arties.data.local.datasource

import co.uk.arties.domain.models.Home

/**
 * Local data source interface for Home feature
 */
interface HomeLocalDataSource {

    suspend fun getHome(): Home?

    suspend fun saveHome(home: Home)

    suspend fun clearHome()

    suspend fun isCacheValid(maxAgeMs: Long): Boolean
}

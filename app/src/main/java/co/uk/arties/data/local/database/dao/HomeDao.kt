package co.uk.arties.data.local.database.dao

import androidx.room.Dao
import androidx.room.Query
import co.uk.arties.data.local.database.BaseDao
import co.uk.arties.data.local.database.entity.HomeEntity
import co.uk.arties.data.local.database.entity.HomeCategoryEntity
import co.uk.arties.data.local.database.entity.HomeItemEntity

@Dao
interface HomeDao : BaseDao<HomeEntity> {

    @Query("SELECT * FROM home_cache LIMIT 1")
    suspend fun getHomeCache(): HomeEntity?

    @Query("DELETE FROM home_cache")
    override suspend fun deleteAll()

    @Query("SELECT * FROM home_items WHERE id = :id")
    suspend fun getHomeItemById(id: Int): HomeItemEntity?

    @Query("SELECT * FROM home_categories WHERE id = :id")
    suspend fun getHomeCategoryById(id: Int): HomeCategoryEntity?

    @Query("DELETE FROM home_items")
    suspend fun deleteAllItems()

    @Query("DELETE FROM home_categories")
    suspend fun deleteAllCategories()
}

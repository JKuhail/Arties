package co.uk.arties.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import co.uk.arties.data.local.database.dao.HomeDao
import co.uk.arties.data.local.database.entity.HomeEntity
import co.uk.arties.data.local.database.entity.HomeCategoryEntity
import co.uk.arties.data.local.database.entity.HomeItemEntity

@Database(
    entities = [
        HomeEntity::class,
        HomeItemEntity::class,
        HomeCategoryEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class ArtiesDatabase : RoomDatabase() {

    abstract fun homeDao(): HomeDao

    companion object {
        @Volatile
        private var INSTANCE: ArtiesDatabase? = null

        fun getInstance(context: Context): ArtiesDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: buildDatabase(context).also { INSTANCE = it }
            }
        }

        private fun buildDatabase(context: Context): ArtiesDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                ArtiesDatabase::class.java,
                "arties_database"
            )
                .fallbackToDestructiveMigration(false)
                .build()
        }
    }
}

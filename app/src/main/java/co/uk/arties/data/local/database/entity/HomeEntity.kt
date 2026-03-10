package co.uk.arties.data.local.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Entity(tableName = "home_cache")
@Serializable
data class HomeEntity(
    @PrimaryKey
    val id: Int = 1, // Single row cache

    @ColumnInfo(name = "notifications_count")
    val notificationsCount: Int,

    @ColumnInfo(name = "featured_artists_json")
    val featuredArtistsJson: String, // JSON string of List<HomeItemEntity>

    @ColumnInfo(name = "featured_categories_json")
    val featuredCategoriesJson: String,

    @ColumnInfo(name = "home_categories_json")
    val homeCategoriesJson: String,

    @ColumnInfo(name = "cached_at")
    val cachedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "home_items")
@Serializable
data class HomeItemEntity(
    @PrimaryKey
    val id: Int,

    @ColumnInfo(name = "title")
    val title: String,

    @ColumnInfo(name = "subtitle")
    val subtitle: String?,

    @ColumnInfo(name = "image")
    val image: String, // JSON array string

    @ColumnInfo(name = "price")
    val price: Double?,

    @ColumnInfo(name = "is_liked")
    val isLiked: Boolean,

    @ColumnInfo(name = "type")
    val type: String // "artist", "category", "product"
)

@Entity(tableName = "home_categories")
@Serializable
data class HomeCategoryEntity(
    @PrimaryKey
    val id: Int,

    @ColumnInfo(name = "title")
    val title: String,

    @ColumnInfo(name = "items_json")
    val itemsJson: String // JSON string of List<HomeItemEntity>
)

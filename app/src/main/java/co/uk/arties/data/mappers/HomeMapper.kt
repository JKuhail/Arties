package co.uk.arties.data.mappers

import co.uk.arties.data.local.database.entity.HomeCategoryEntity
import co.uk.arties.data.local.database.entity.HomeEntity
import co.uk.arties.data.local.database.entity.HomeItemEntity
import co.uk.arties.data.remote.dtos.HomeCategoryDto
import co.uk.arties.data.remote.dtos.HomeDto
import co.uk.arties.data.remote.dtos.HomeItemDto
import co.uk.arties.domain.models.Home
import co.uk.arties.domain.models.HomeCategory
import co.uk.arties.domain.models.HomeItem
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json

/**
 * HomeMapper implementation of BaseMapper interface
 * Provides bidirectional mapping between DTO, Entity, and Domain models
 */
class HomeMapper(private val json: Json) : BaseMapper<Home, HomeEntity, HomeDto> {

    override fun entityToDomain(entity: HomeEntity): Home {
        val itemSerializer = ListSerializer(HomeItemEntity.serializer())
        val categorySerializer = ListSerializer(HomeCategoryEntity.serializer())

        return Home(
            notificationsCount = entity.notificationsCount,
            featuredArtists = json.decodeFromString(
                itemSerializer,
                entity.featuredArtistsJson
            ).map { it.toHomeItem() },
            featuredCategories = json.decodeFromString(
                itemSerializer,
                entity.featuredCategoriesJson
            ).map { it.toHomeItem() },
            homeCategories = json.decodeFromString(
                categorySerializer,
                entity.homeCategoriesJson
            ).map { it.toHomeCategory() }
        )
    }

    override fun domainToEntity(domain: Home): HomeEntity {
        val itemSerializer = ListSerializer(HomeItemEntity.serializer())
        val categorySerializer = ListSerializer(HomeCategoryEntity.serializer())

        return HomeEntity(
            id = 1, // Single row cache
            notificationsCount = domain.notificationsCount,
            featuredArtistsJson = json.encodeToString(
                itemSerializer,
                domain.featuredArtists.map { it.toEntity() }
            ),
            featuredCategoriesJson = json.encodeToString(
                itemSerializer,
                domain.featuredCategories.map { it.toEntity() }
            ),
            homeCategoriesJson = json.encodeToString(
                categorySerializer,
                domain.homeCategories.map { it.toEntity() }
            ),
            cachedAt = System.currentTimeMillis()
        )
    }

    override fun dtoToDomain(dto: HomeDto): Home {
        return Home(
            notificationsCount = dto.notificationsCount,
            featuredArtists = dto.featuredArtists.map { it.toHomeItem() },
            featuredCategories = dto.featuredCategories.map { it.toHomeItem() },
            homeCategories = dto.homeCategories.map { it.toHomeCategory() }
        )
    }

    override fun domainToDto(domain: Home): HomeDto {
        // This would be used for POST/PUT requests
        // Not typically needed for Home data (read-only)
        throw NotImplementedError("Domain to DTO conversion not needed for Home")
    }

    // ========== Component Mappers ==========

    fun HomeCategoryEntity.toHomeCategory(): HomeCategory {
        val itemSerializer = ListSerializer(HomeItemEntity.serializer())

        return HomeCategory(
            id = id,
            title = title,
            homeItems = Json.decodeFromString(
                itemSerializer,
                itemsJson
            ).map { it.toHomeItem() }
        )
    }

    fun HomeCategory.toEntity(): HomeCategoryEntity {
        val itemSerializer = ListSerializer(HomeItemEntity.serializer())

        return HomeCategoryEntity(
            id = id,
            title = title,
            itemsJson = Json.encodeToString(
                itemSerializer,
                homeItems.map { it.toEntity() }
            )
        )
    }

    fun HomeItemEntity.toHomeItem(): HomeItem {
        return HomeItem(
            id = id,
            title = title,
            artist = subtitle ?: "",
            price = price,
            image = image,
            isLiked = isLiked
        )
    }

    fun HomeItem.toEntity(): HomeItemEntity {
        return HomeItemEntity(
            id = id,
            title = title,
            subtitle = artist?.takeIf { it.isNotEmpty() },
            image = image ?: "",
            price = price,
            isLiked = isLiked,
            type = if (price != null) "product" else "category"
        )
    }
}

// ========== Extension Functions for Direct Use (Legacy Support) ==========

fun HomeDto.toHome(): Home {
    return Home(
        notificationsCount = notificationsCount,
        featuredArtists = featuredArtists.map { it.toHomeItem() },
        featuredCategories = featuredCategories.map { it.toHomeItem() },
        homeCategories = homeCategories.map { it.toHomeCategory() }
    )
}

fun HomeCategoryDto.toHomeCategory(): HomeCategory {
    return HomeCategory(
        title = title,
        id = id,
        homeItems = homeItems.map { it.toHomeItem() }
    )
}

fun HomeItemDto.toHomeItem(): HomeItem {
    return HomeItem(
        id = id,
        title = title,
        artist = artist,
        price = price,
        image = imageUrl,
        isLiked = isLiked
    )
}

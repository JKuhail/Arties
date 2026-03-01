package co.uk.arties.data.remote.dtos

import kotlinx.serialization.Serializable

@Serializable
data class HomeDto(
    val notificationsCount: Int,
    val featuredArtists: List<HomeItemDto>,
    val featuredCategories: List<HomeItemDto>,
    val homeCategories: List<HomeCategoryDto>
)

@Serializable
data class HomeCategoryDto(
    val title: String,
    val id: Int,
    val homeItems: List<HomeItemDto>
)

@Serializable
data class HomeItemDto(
    val id: Int,
    val title: String,
    val artist: String?,
    val price: Double?,
    val imageUrl: String?,
    val isLiked: Boolean
)
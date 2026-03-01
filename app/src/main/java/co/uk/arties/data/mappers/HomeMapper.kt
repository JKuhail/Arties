package co.uk.arties.data.mappers

import co.uk.arties.data.remote.dtos.HomeCategoryDto
import co.uk.arties.data.remote.dtos.HomeDto
import co.uk.arties.data.remote.dtos.HomeItemDto
import co.uk.arties.domain.models.Home
import co.uk.arties.domain.models.HomeCategory
import co.uk.arties.domain.models.HomeItem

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
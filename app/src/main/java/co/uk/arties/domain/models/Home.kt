package co.uk.arties.domain.models

data class Home(
    val notificationsCount: Int = 0,
    val featuredArtists: List<HomeItem>,
    val featuredCategories: List<HomeItem>,
    val homeCategories: List<HomeCategory>
)

data class HomeCategory(
    val title: String,
    val id: Int,
    val homeItems: List<HomeItem>
)

data class HomeItem(
    val id: Int,
    val title: String,
    val artist: String?,
    val price: Double?,
    val image: String?,
    var isLiked: Boolean
)
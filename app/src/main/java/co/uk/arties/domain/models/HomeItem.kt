package co.uk.arties.domain.models

data class HomeItem(
    val id: Int,
    val title: String,
    val artist: String,
    val price: Double,
    val image: Int,
    val isLiked: Boolean
)

data class ProductDetails(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val image: List<Int>,
    val category: List<Category>,
    val sizes: List<String>,
    val selectedSize: String,
    val dimensions: String,
    val colours: List<String>,
    val selectedColour: String,
    val quantity: Int,
    val relatedProducts: List<HomeItem>,
    val isLiked: Boolean
)

data class CartItem(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val image: List<Int>,
    val quantity: Int,
)

data class WishlistItem(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val image: List<Int>,
    val isLiked: Boolean
)

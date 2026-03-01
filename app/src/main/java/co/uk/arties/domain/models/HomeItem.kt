package co.uk.arties.domain.models



data class ProductDetails(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val image: List<String>,
    val category: List<Category>,
    val sizes: List<String>,
    val selectedSize: String,
    val dimensions: String,
    val colours: List<String>,
    val selectedColour: String,
    val quantity: Int,
    val relatedProducts: List<HomeItem>,
    val isLiked: Boolean,
    val shareUrl: String? = null,
    val artistId: Int? = null,
    val artistName: String? = null,
    val artistProfilePhotoURL: String? = null
)

data class CartItem(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val image: List<String>,
    val quantity: Int,
)

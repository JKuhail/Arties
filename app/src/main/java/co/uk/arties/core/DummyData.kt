package co.uk.arties.core

import co.uk.arties.R
import co.uk.arties.domain.models.Artist
import co.uk.arties.domain.models.CartItem
import co.uk.arties.domain.models.Category
import co.uk.arties.domain.models.Home
import co.uk.arties.domain.models.HomeCategory
import co.uk.arties.domain.models.Product
import co.uk.arties.domain.models.WishlistItem
import co.uk.arties.presentation.customer.main.home.HomeUiState


val dummyCategory = Category(
    id = 1,
    title = "Shirts",
    image = R.drawable.dummy_product_image,
    description = ""
)

val dummyProduct = Product(
    id = 2,
    title = "Golden Forest",
    artist = "Luna Art Studio",
    price = 19.99,
    image = R.drawable.dummy_product_image,
    isLiked = false
)

val dummyArtist = Artist(
    id = 2,
    name = "Van Gogh",
    username = "van_gogh",
    bio = "Dutch post-impressionist painter",
    profilePic = R.drawable.dummy_artist_pic
)

val dummyHomeCategory = HomeCategory(
    id = 1,
    title = "Chairs",
    products = listOf(dummyProduct, dummyProduct, dummyProduct)
)

val dummyHome = Home(
    notificationsCount = 5,
    slider = listOf(
        R.drawable.dummy_slider_image,
        R.drawable.dummy_slider_image,
        R.drawable.dummy_slider_image
    ),
    categories = listOf(
        dummyCategory,
        dummyCategory,
        dummyCategory,
        dummyCategory,
        dummyCategory,
        dummyCategory,
        dummyCategory
    ),
    homeCategories = listOf(dummyHomeCategory, dummyHomeCategory, dummyHomeCategory)
)

val dummyHomeUiState = HomeUiState(
    isLoading = false,
    homeData = dummyHome,
    exception = null
)

val dummyCartItem = CartItem(
    id = 87645,
    title = "Elegant Chair",
    description = "Elegant Chair with modern design",
    price = 149.99,
    image = listOf(R.drawable.dummy_product_image),
    quantity = 2
)

/*val dummyCartUiState = CartUiState(
    isLoading = false,
    cartData = listOf(
        dummyCartItem,
        dummyCartItem,
        dummyCartItem,
        dummyCartItem,
        dummyCartItem,
        dummyCartItem
    ),
    totalPrice = 149.99,
    exception = null
)*/

val dummyWishlistItem = WishlistItem(
    id = 87645,
    title = "Elegant Chair",
    description = "Elegant Chair with modern design",
    price = 149.99,
    isLiked = true,
    image = listOf(R.drawable.dummy_product_image)
)

/*val dummyWishlistUiState = WishlistUiState(
    isLoading = false,
    wishlistData = listOf(
        dummyWishlistItem,
        dummyWishlistItem,
        dummyWishlistItem,
        dummyWishlistItem,
        dummyWishlistItem,
        dummyWishlistItem
    ),
    exception = null
)*/

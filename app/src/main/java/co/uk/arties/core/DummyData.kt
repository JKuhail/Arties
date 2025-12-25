package co.uk.arties.core

import co.uk.arties.R
import co.uk.arties.domain.models.Artist
import co.uk.arties.domain.models.CartItem
import co.uk.arties.domain.models.Category
import co.uk.arties.domain.models.Feed
import co.uk.arties.domain.models.Home
import co.uk.arties.domain.models.HomeCategory
import co.uk.arties.domain.models.HomeItem
import co.uk.arties.domain.models.WishlistItem
import co.uk.arties.presentation.customer.main.cart.CartUiState
import co.uk.arties.presentation.customer.main.feed.FeedUiState
import co.uk.arties.presentation.customer.main.home.HomeUiState


val dummyCategory = HomeItem(
    id = 1,
    title = "Shirts",
    image = R.drawable.dummy_product_image,
    artist = "Luna Art Studio",
    price = 19.99,
    isLiked = false
)

val dummyProduct = HomeItem(
    id = 2,
    title = "Golden Forest",
    artist = "Luna Art Studio",
    price = 19.99,
    image = R.drawable.dummy_product_image,
    isLiked = false
)

val dummyArtist = HomeItem(
    id = 2,
    title = "Van Gogh",
    artist = "Luna Art Studio",
    price = 19.99,
    image = R.drawable.dummy_artist_pic,
    isLiked = false
)

val dummyHomeCategory = HomeCategory(
    id = 1,
    title = "Chairs",
    homeItems = listOf(dummyProduct, dummyProduct, dummyProduct, dummyProduct)
)

val dummyArtistsHomeCategory = HomeCategory(
    id = 1,
    title = "Featured Artists",
    homeItems = listOf(dummyArtist, dummyArtist, dummyArtist, dummyArtist, dummyArtist)
)

val dummyHomeCategories = HomeCategory(
    id = 1,
    title = "Categories",
    homeItems = listOf(dummyCategory, dummyCategory, dummyCategory, dummyCategory)
)

val dummyHome = Home(
    notificationsCount = 5,
    homeCategories = listOf(dummyHomeCategory, dummyHomeCategory, dummyHomeCategory)
)

val dummyHomeUiState = HomeUiState(
    isLoading = false,
    homeData = dummyHome,
    exception = null
)

val dummyFeed = Feed(
    id = "asfdsfs84dfd",
    artistId = "sfsd78746dsf",
    artistProfilePhotoURL = "",
    content = "This is the content of this artist update. An image is shown below!\nYou can click on the image to see more details.",
    createdAt = "",
    upvote = 424,
    downvote = 35,
    mediaURLs = emptyList(),
    artistName = "Jad Kuhail"
)

val dummyFeedUiState = FeedUiState(
    isLoading = false,
    feedData = listOf(dummyFeed, dummyFeed, dummyFeed, dummyFeed, dummyFeed),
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

val dummyCartUiState = CartUiState(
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
)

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

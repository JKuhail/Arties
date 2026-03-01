package co.uk.arties.core

import co.uk.arties.R
import co.uk.arties.domain.models.CartItem
import co.uk.arties.domain.models.Category
import co.uk.arties.domain.models.Feed
import co.uk.arties.domain.models.Home
import co.uk.arties.domain.models.HomeCategory
import co.uk.arties.domain.models.HomeItem
import co.uk.arties.domain.models.ProductDetails


val dummyCategory = HomeItem(
    id = 1,
    title = "Shirts",
    image = "https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?q=80&w=400&h=600&auto=format&fit=crop",
    artist = "Luna Art Studio",
    price = 19.99,
    isLiked = false
)

val dummyProduct = HomeItem(
    id = 2,
    title = "Golden Forest",
    artist = "Luna Art Studio",
    price = 19.99,
    image = "https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?q=80&w=400&h=600&auto=format&fit=crop",
    isLiked = false
)

val dummyProductDetails = ProductDetails(
    id = 1,
    title = "Golden Forest",
    description = "This is the content of this artist update. An image is shown below!\nYou can click on the image to see more details.",
    price = 149.9,
    image = listOf(
        "https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?q=80&w=400&h=600&auto=format&fit=crop",
        "https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?q=80&w=400&h=600&auto=format&fit=crop",
        "https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?q=80&w=400&h=600&auto=format&fit=crop"
    ),
    category = listOf(
        Category(
            id = 1,
            title = "Shirts",
            description = "This is the content",
            image = R.drawable.dummy_shirt,
            products = listOf()
        )
    ),
    sizes = listOf("S", "M", "L", "XL"),
    selectedSize = "S",
    dimensions = "",
    colours = listOf(),
    selectedColour = "",
    quantity = 1,
    relatedProducts = listOf(
        dummyProduct.copy(id = 1),
        dummyProduct.copy(id = 2),
        dummyProduct.copy(id = 3),
        dummyProduct.copy(id = 4)
    ),
    isLiked = false
)

val dummyArtist = HomeItem(
    id = 2,
    title = "Van Gogh",
    artist = "Luna Art Studio",
    price = 19.99,
    image = "https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?q=80&w=400&h=600&auto=format&fit=crop",
    isLiked = false
)

val dummyHomeCategory = HomeCategory(
    id = 1,
    title = "Chairs",
    homeItems = listOf(
        dummyProduct.copy(id = 1),
        dummyProduct.copy(id = 2),
        dummyProduct.copy(id = 3),
        dummyProduct.copy(id = 4)
    )
)

val dummyArtistsHomeCategory = HomeCategory(
    id = 1,
    title = "Featured Artists",
    homeItems = listOf(
        dummyArtist.copy(id = 1),
        dummyArtist.copy(id = 2),
        dummyArtist.copy(id = 3),
        dummyArtist.copy(id = 4),
        dummyArtist.copy(id = 5)
    )
)

val dummyHomeCategories = HomeCategory(
    id = 1,
    title = "Categories",
    homeItems = listOf(
        dummyCategory.copy(id = 1),
        dummyCategory.copy(id = 2),
        dummyCategory.copy(id = 3),
        dummyCategory.copy(id = 4)
    )
)

val dummyHome = Home(
    notificationsCount = 5,
    featuredArtists = emptyList(),
    featuredCategories = emptyList(),
    homeCategories = listOf(
        dummyHomeCategory.copy(id = 1),
        dummyHomeCategory.copy(id = 2),
        dummyHomeCategory.copy(id = 3)
    )
)

val dummyHomeUiState =
    _root_ide_package_.co.uk.arties.presentation.screens.main.home.state.HomeUiState(
        isLoading = false,
        homeData = dummyHome,
        error = null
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

val dummyFeedUiState =
    _root_ide_package_.co.uk.arties.presentation.screens.main.feed.state.FeedUiState(
        isLoading = false,
        feedData = listOf(dummyFeed, dummyFeed, dummyFeed, dummyFeed, dummyFeed),
        exception = null
    )

val dummyCartItem = CartItem(
    id = 87645,
    title = "Elegant Chair",
    description = "Elegant Chair with modern design",
    price = 49.99,
    image = listOf("https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?q=80&w=400&h=600&auto=format&fit=crop"),
    quantity = 1
)

val dummyCartUiState =
    _root_ide_package_.co.uk.arties.presentation.screens.main.cart.state.CartUiState(
        isLoading = false,
        cartData = listOf(
            dummyCartItem.copy(id = 1),
            dummyCartItem.copy(id = 2),
            dummyCartItem.copy(id = 3),
            dummyCartItem.copy(id = 4),
            dummyCartItem.copy(id = 5),
            dummyCartItem.copy(id = 6)
        ),
        exception = null
    )

val dummyWishlistUiState =
    _root_ide_package_.co.uk.arties.presentation.screens.main.wishlist.state.WishlistUiState(
        isLoading = false,
        wishlistData = listOf(
            dummyProduct.copy(id = 1),
            dummyProduct.copy(id = 2),
            dummyProduct.copy(id = 3),
            dummyProduct.copy(id = 4),
            dummyProduct.copy(id = 5),
            dummyProduct.copy(id = 6)
        ),
        exception = null
    )

package co.uk.arties.presentation.customer.screens.product.state

sealed class ProductEvent {
    object OnBackClicked : ProductEvent()
    data class OnLikeClicked(val id: Int) : ProductEvent()
    data class OnShareClicked(val url: String) : ProductEvent()

    data class OnImageClicked(val imageId: String) : ProductEvent()

    data class OnReviewsClicked(val id: Int) : ProductEvent()

    data class OnArtistClicked(val artistId: Int) : ProductEvent()
    data class OnFollowClicked(val artistId: Int) : ProductEvent()

    data class OnColorSelected(val colorId: Int) : ProductEvent()
    data class OnSizeSelected(val sizeId: Int) : ProductEvent()
    data class OnQuantityChanged(val quantity: Int) : ProductEvent()

    data class OnSeeMoreClicked(val categoryId: Int) : ProductEvent()
    data class OnProductClicked(val productId: Int) : ProductEvent()

    data class OnAddToCartClicked(val productId: Int) : ProductEvent()
    data class OnBuyNowClicked(val productId: Int) : ProductEvent()

}
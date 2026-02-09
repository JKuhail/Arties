package co.uk.arties.presentation.customer.screens.product.state

sealed class ProductEffect {
    object NavigateBack : ProductEffect()

    data class NavigateToImage(val imageId: String) : ProductEffect()

    data class NavigateToReviews(val id: Int) : ProductEffect()

    data class NavigateToArtist(val artistId: Int) : ProductEffect()

    data class NavigateToCategory(val categoryId: Int) : ProductEffect()
    data class NavigateToProduct(val productId: Int) : ProductEffect()

    data class NavigateToCheckout(val productId: Int) : ProductEffect()

}
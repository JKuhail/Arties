package co.uk.arties.presentation.customer.screens.main.wishlist


sealed class WishlistEffect {
    data class NavigateToProduct(val productId: Int) : WishlistEffect()
}
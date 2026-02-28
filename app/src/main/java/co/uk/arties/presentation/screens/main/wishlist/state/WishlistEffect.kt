package co.uk.arties.presentation.screens.main.wishlist.state


sealed class WishlistEffect {
    data class NavigateToProduct(val productId: Int) : WishlistEffect()
}
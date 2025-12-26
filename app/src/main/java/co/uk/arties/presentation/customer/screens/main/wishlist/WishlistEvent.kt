package co.uk.arties.presentation.customer.screens.main.wishlist

sealed class WishlistEvent {
    data class OnItemRemoved(val id: Int) : WishlistEvent()
}
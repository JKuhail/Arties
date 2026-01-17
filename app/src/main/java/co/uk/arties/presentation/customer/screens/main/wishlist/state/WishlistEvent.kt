package co.uk.arties.presentation.customer.screens.main.wishlist.state

sealed class WishlistEvent {
    data class OnItemRemoved(val id: Int) : WishlistEvent()
    data class OnItemClicked(val id: Int) : WishlistEvent()
}
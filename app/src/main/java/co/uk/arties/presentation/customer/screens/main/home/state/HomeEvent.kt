package co.uk.arties.presentation.customer.screens.main.home.state

sealed class HomeEvent {
    data class LikeClicked(val categoryId: Int, val productId: Int) : HomeEvent()
    data class ArtistClicked(val artistId: Int) : HomeEvent()
    data class CategoryClicked(val categoryId: Int) : HomeEvent()
    data class SeeMoreClicked(val categoryId: Int) : HomeEvent()
    data class ProductClicked(val productId: Int) : HomeEvent()
    data object NotificationIconClicked : HomeEvent()
    data object ProfileIconClicked : HomeEvent()
    data object SearchIconClicked : HomeEvent()
    data object FilterIconClicked : HomeEvent()
}
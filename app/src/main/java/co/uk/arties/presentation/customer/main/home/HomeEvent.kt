package co.uk.arties.presentation.customer.main.home

sealed class HomeEvent {
    object NotificationIconClicked : HomeEvent()
    object SearchIconClicked : HomeEvent()
    object FilterIconClicked : HomeEvent()
    object ProfileIconClicked : HomeEvent()
    data class  SeeMoreClicked(val categoryId: Int) : HomeEvent()
    data class CategoryClicked(val categoryId: Int) : HomeEvent()
    data class ArtistClicked(val artistId: Int) : HomeEvent()
    data class ProductClicked(val productId: Int) : HomeEvent()
    object CartClicked : HomeEvent()
    data class LikeClicked(val categoryId: Int, val productId: Int) : HomeEvent()
}
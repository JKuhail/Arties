package co.uk.arties.presentation.customer.main.home

sealed class HomeEvent {
    object NotificationIconClicked : HomeEvent()
    object SearchIconClicked : HomeEvent()
    object FilterIconClicked : HomeEvent()
    object ProfileIconClicked : HomeEvent()
    data class  SeeMoreClicked(val id: Int) : HomeEvent()
    data class CategoryClicked(val id: Int) : HomeEvent()
    data class ArtistClicked(val id: Int) : HomeEvent()
    data class ProductClicked(val id: Int) : HomeEvent()
    data class CartClicked(val id: Int) : HomeEvent()
    data class LikeClicked(val id: Int) : HomeEvent()
}
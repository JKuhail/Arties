package co.uk.arties.presentation.customer.main.home

sealed class HomeEvent {
    object NotificationIconClicked : HomeEvent()
    object SearchIconClicked : HomeEvent()
    object FilterIconClicked : HomeEvent()
    object AllCategoriesClicked : HomeEvent()
    data class CategoryClicked(val id: Int) : HomeEvent()
    data class ProductClicked(val id: Int) : HomeEvent()
    data class CartClicked(val id: Int) : HomeEvent()
    data class WishlistClicked(val id: Int) : HomeEvent()
}
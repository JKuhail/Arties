package co.uk.arties.presentation.customer.screens.main.home.state

sealed class HomeEffect {
    object NavigateToProfile : HomeEffect()
    object NavigateToSearch : HomeEffect()
    object NavigateToNotifications : HomeEffect()
    data class NavigateToProduct(val productId: Int) : HomeEffect()
    data class NavigateToCategory(val categoryId: Int) : HomeEffect()
    data class NavigateToArtistProfile(val artistId: Int) : HomeEffect()
}
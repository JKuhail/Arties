package co.uk.arties.presentation.customer.screens.main.wishlist.state

import co.uk.arties.domain.models.HomeItem

data class WishlistUiState(
    val isLoading: Boolean = false,
    val wishlistData: List<HomeItem>? = null,
    val exception: Exception? = null
)

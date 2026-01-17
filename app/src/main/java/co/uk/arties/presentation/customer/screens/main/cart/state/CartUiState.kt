package co.uk.arties.presentation.customer.screens.main.cart.state

import co.uk.arties.domain.models.CartItem

data class CartUiState(
    val isLoading: Boolean = false,
    val cartData: List<CartItem>? = null,
    val exception: Exception? = null
)

package co.uk.arties.presentation.customer.screens.main.cart

import co.uk.arties.domain.models.CartItem

data class CartUiState(
    val isLoading: Boolean = false,
    val cartData: List<CartItem>? = null,
    var totalPrice: Double = 0.0,
    val exception: Exception? = null
)

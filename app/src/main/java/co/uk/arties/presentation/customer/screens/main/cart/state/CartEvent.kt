package co.uk.arties.presentation.customer.screens.main.cart.state

sealed class CartEvent {
    data class OnProductClicked(val productId: Int) : CartEvent()
    data class OnQuantityIncreased(val productId: Int) : CartEvent()
    data class OnQuantityDecreased(val productId: Int) : CartEvent()
    object OnCheckoutClicked : CartEvent()
}
package co.uk.arties.presentation.screens.main.cart.state

sealed class CartEffect {
    data class NavigateToProduct(val id: Int) : CartEffect()
    object NavigateToCheckout : CartEffect()
}
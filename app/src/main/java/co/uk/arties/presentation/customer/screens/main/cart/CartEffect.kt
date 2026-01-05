package co.uk.arties.presentation.customer.screens.main.cart

sealed class CartEffect {
    data class NavigateToProduct(val id: Int) : CartEffect()
    object NavigateToCheckout : CartEffect()
}
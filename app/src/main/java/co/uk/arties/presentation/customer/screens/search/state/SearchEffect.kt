package co.uk.arties.presentation.customer.screens.search.state

sealed class SearchEffect {
    data class NavigateToProduct(val productId: Int) : SearchEffect()
    data object NavigateBack : SearchEffect()
}
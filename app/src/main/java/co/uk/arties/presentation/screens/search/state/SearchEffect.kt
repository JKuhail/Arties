package co.uk.arties.presentation.screens.search.state

sealed class SearchEffect {
    data class NavigateToProduct(val productId: Int) : SearchEffect()
    data object NavigateBack : SearchEffect()
}
package co.uk.arties.presentation.customer.screens.category.state

sealed class CategoryEffect {
    data object NavigateBack : CategoryEffect()
    data class NavigateToProduct(val id: Int) : CategoryEffect()
}
package co.uk.arties.presentation.screens.category.state

sealed class CategoryEvent {
    data object OnBackPressed : CategoryEvent()
    data class OnItemClicked(val id: Int) : CategoryEvent()
}
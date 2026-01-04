package co.uk.arties.presentation.customer.screens.category

sealed class CategoryEvent {
    data class OnItemClicked(val id: Int) : CategoryEvent()
    object OnBackPressed: CategoryEvent()
}
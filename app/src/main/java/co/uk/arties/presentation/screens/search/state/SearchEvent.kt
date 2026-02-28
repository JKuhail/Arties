package co.uk.arties.presentation.screens.search.state

sealed class SearchEvent {
    data class OnSearchQueryChanged(val query: String) : SearchEvent()
    data class OnProductClicked(val productId: Int) : SearchEvent()
    data object OnBackClicked : SearchEvent()
}
package co.uk.arties.presentation.customer.screens.search.state

import co.uk.arties.domain.models.HomeItem

data class SearchUiState(
    val searchQuery: String = "",
    val searchResults: List<HomeItem> = emptyList(),
    val isLoading: Boolean = false
)
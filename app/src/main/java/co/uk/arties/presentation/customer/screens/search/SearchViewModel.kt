package co.uk.arties.presentation.customer.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.presentation.customer.screens.search.state.SearchEffect
import co.uk.arties.presentation.customer.screens.search.state.SearchEvent
import co.uk.arties.presentation.customer.screens.search.state.SearchUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SearchViewModel : ViewModel() {

    private val _state = MutableStateFlow(SearchUiState())
    val state: StateFlow<SearchUiState> = _state
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            SearchUiState()
        )

    private val _effect = Channel<SearchEffect>()
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: SearchEvent) {
        when (event) {
            is SearchEvent.OnSearchQueryChanged -> {
                _state.update { it.copy(searchQuery = event.query) }
            }

            is SearchEvent.OnProductClicked -> {
                viewModelScope.launch {
                    _effect.send(SearchEffect.NavigateToProduct(event.productId))
                }
            }

            SearchEvent.OnBackClicked -> {
                viewModelScope.launch {
                    _effect.send(SearchEffect.NavigateBack)
                }
            }
        }
    }
}
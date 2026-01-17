package co.uk.arties.presentation.customer.screens.main.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.core.dummyFeedUiState
import co.uk.arties.presentation.customer.screens.main.feed.state.FeedEffect
import co.uk.arties.presentation.customer.screens.main.feed.state.FeedEvent
import co.uk.arties.presentation.customer.screens.main.feed.state.FeedUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FeedViewModel : ViewModel() {

    private val _state = MutableStateFlow(FeedUiState())
    val state: StateFlow<FeedUiState> = _state
        .onStart {
            loadFeed()
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = FeedUiState()
        )

    private val _effect = Channel<FeedEffect>()
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: FeedEvent) {
        when (event) {
            is FeedEvent.OnArtistClicked -> {
                viewModelScope.launch {
                    _effect.send(FeedEffect.NavigateToArtist(event.id))
                }
            }

            is FeedEvent.OnItemClicked -> {
                viewModelScope.launch {
                    _effect.send(FeedEffect.NavigateToProduct(event.id))
                }
            }

            is FeedEvent.OnLikeClicked -> {

            }

            FeedEvent.OnRefresh -> {

            }
        }
    }

    private fun loadFeed() {
        viewModelScope.launch {
            _state.update { currentState ->
                currentState.copy(
                    isLoading = true
                )
            }
            delay(2000)
            _state.update { currentState ->
                currentState.copy(
                    isLoading = false,
                    feedData = dummyFeedUiState.feedData
                )
            }
        }
    }
}
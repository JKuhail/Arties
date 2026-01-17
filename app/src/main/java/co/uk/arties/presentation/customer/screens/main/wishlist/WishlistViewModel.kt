package co.uk.arties.presentation.customer.screens.main.wishlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.core.dummyWishlistUiState
import co.uk.arties.presentation.customer.screens.main.wishlist.state.WishlistEffect
import co.uk.arties.presentation.customer.screens.main.wishlist.state.WishlistEffect.*
import co.uk.arties.presentation.customer.screens.main.wishlist.state.WishlistEvent
import co.uk.arties.presentation.customer.screens.main.wishlist.state.WishlistUiState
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

class WishlistViewModel : ViewModel() {

    private val _state = MutableStateFlow(WishlistUiState())
    val state: StateFlow<WishlistUiState> = _state
        .onStart { loadWishlist() }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            WishlistUiState()
        )

    private val _effect = Channel<WishlistEffect>()
    val effect = _effect.receiveAsFlow()


    fun onEvent(event: WishlistEvent) {
        when (event) {
            is WishlistEvent.OnItemRemoved -> {
                //todo: implement api request
                _state.update { currentState ->
                    currentState.copy(
                        wishlistData = currentState.wishlistData?.filter { it.id != event.id }
                    )
                }
            }

            is WishlistEvent.OnItemClicked -> {
                viewModelScope.launch {
                    _effect.send(NavigateToProduct(event.id))
                }
            }
        }
    }

    private fun loadWishlist() {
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
                    wishlistData = dummyWishlistUiState.wishlistData
                )
            }
        }
    }
}
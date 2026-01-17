package co.uk.arties.presentation.customer.screens.main.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.core.dummyCartUiState
import co.uk.arties.presentation.customer.screens.main.cart.state.CartEffect
import co.uk.arties.presentation.customer.screens.main.cart.state.CartEvent
import co.uk.arties.presentation.customer.screens.main.cart.state.CartUiState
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

class CartViewModel : ViewModel() {

    private val _state = MutableStateFlow(CartUiState())
    val state: StateFlow<CartUiState> = _state
        .onStart {
            loadCart()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            CartUiState()
        )

    private val _effect = Channel<CartEffect>()
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: CartEvent) {
        when (event) {
            CartEvent.OnCheckoutClicked -> {
                viewModelScope.launch {
                    _effect.send(CartEffect.NavigateToCheckout)
                }
            }

            is CartEvent.OnProductClicked -> {
                viewModelScope.launch {
                    _effect.send(CartEffect.NavigateToProduct(event.productId))
                }
            }

            is CartEvent.OnQuantityIncreased -> {
                _state.update { currentState ->
                    currentState.copy(
                        cartData = currentState.cartData?.map { item ->
                            if (item.id == event.productId) {
                                item.copy(quantity = item.quantity + 1)
                            } else {
                                item
                            }
                        }
                    )
                }
            }

            is CartEvent.OnQuantityDecreased -> {
                _state.update { currentState ->
                    currentState.copy(
                        cartData = currentState.cartData?.map { item ->
                            if (item.id == event.productId) {
                                item.copy(quantity = item.quantity - 1)
                            } else {
                                item
                            }
                        }
                    )
                }
            }
        }
    }

    private fun loadCart() {
        viewModelScope.launch {
            _state.update { currentState ->
                currentState.copy(
                    isLoading = true
                )
            }
            delay(1000)
            _state.update { currentState ->
                currentState.copy(
                    isLoading = false,
                    cartData = dummyCartUiState.cartData
                )
            }
        }
    }
}
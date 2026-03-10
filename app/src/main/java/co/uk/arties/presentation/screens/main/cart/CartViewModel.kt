package co.uk.arties.presentation.screens.main.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.core.dummyCartUiState
import co.uk.arties.presentation.screens.main.cart.state.CartUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CartViewModel : ViewModel() {

    private val _state = MutableStateFlow(CartUiState())
    val state: StateFlow<CartUiState> = _state
        .onStart { loadCart() }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            CartUiState()
        )

    fun onQuantityIncreased(productId: Int) {
        _state.update { currentState ->
            currentState.copy(
                cartData = currentState.cartData?.map { item ->
                    if (item.id == productId) {
                        item.copy(quantity = item.quantity + 1)
                    } else {
                        item
                    }
                }
            )
        }
    }

    fun onQuantityDecreased(productId: Int) {
        _state.update { currentState ->
            currentState.copy(
                cartData = currentState.cartData?.map { item ->
                    if (item.id == productId) {
                        item.copy(quantity = item.quantity - 1)
                    } else {
                        item
                    }
                }
            )
        }
    }

    private fun loadCart() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            delay(1000)
            _state.update {
                it.copy(
                    isLoading = false,
                    cartData = dummyCartUiState.cartData
                )
            }
        }
    }
}

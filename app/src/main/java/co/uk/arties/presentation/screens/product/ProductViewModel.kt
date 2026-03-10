package co.uk.arties.presentation.screens.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.core.dummyProductDetails
import co.uk.arties.presentation.screens.product.state.ProductUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val _state: MutableStateFlow<ProductUiState> = MutableStateFlow(ProductUiState())
    val state: StateFlow<ProductUiState> = _state
        .onStart { loadProductDetails() }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            ProductUiState()
        )

    fun onQuantityChanged(quantity: Int) {
        _state.update { currentState ->
            currentState.copy(
                productData = currentState.productData?.copy(quantity = quantity)
            )
        }
    }

    private fun loadProductDetails() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            delay(2000)
            _state.update {
                it.copy(
                    isLoading = false,
                    productData = dummyProductDetails
                )
            }
        }
    }
}

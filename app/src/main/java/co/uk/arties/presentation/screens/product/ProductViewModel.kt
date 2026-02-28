package co.uk.arties.presentation.screens.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.core.dummyProductDetails
import co.uk.arties.presentation.screens.product.state.ProductEffect
import co.uk.arties.presentation.screens.product.state.ProductEvent
import co.uk.arties.presentation.screens.product.state.ProductUiState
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

class ProductViewModel : ViewModel() {

    private val _state: MutableStateFlow<ProductUiState> = MutableStateFlow(ProductUiState())
    val state: StateFlow<ProductUiState> = _state
        .onStart { loadProductDetails() }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            ProductUiState()
        )

    private val _effect = Channel<ProductEffect>()
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: ProductEvent) {
        when (event) {
            is ProductEvent.OnAddToCartClicked -> {

            }

            is ProductEvent.OnArtistClicked -> {
                viewModelScope.launch {
                    _effect.send(ProductEffect.NavigateToArtist(event.artistId))
                }
            }

            ProductEvent.OnBackClicked -> {
                viewModelScope.launch {
                    _effect.send(ProductEffect.NavigateBack)
                }
            }

            is ProductEvent.OnBuyNowClicked -> {
                viewModelScope.launch {
                    _effect.send(ProductEffect.NavigateToCheckout(event.productId))
                }
            }

            is ProductEvent.OnColorSelected -> {

            }

            is ProductEvent.OnFollowClicked -> {

            }

            is ProductEvent.OnImageClicked -> {
                viewModelScope.launch {
                    _effect.send(ProductEffect.NavigateToImage(event.imageId))
                }
            }

            is ProductEvent.OnLikeClicked -> {

            }

            is ProductEvent.OnProductClicked -> {
                viewModelScope.launch {
                    _effect.send(ProductEffect.NavigateToProduct(event.productId))
                }
            }

            is ProductEvent.OnQuantityChanged -> {
                viewModelScope.launch {
                    _state.update { currentState ->
                        currentState.copy(
                            productData = currentState.productData?.copy(
                                quantity = event.quantity
                            )
                        )
                    }
                }
            }

            is ProductEvent.OnReviewsClicked -> {
                viewModelScope.launch {
                    _effect.send(ProductEffect.NavigateToReviews(event.id))
                }
            }

            is ProductEvent.OnSeeMoreClicked -> {
                viewModelScope.launch {
                    _effect.send(ProductEffect.NavigateToCategory(event.categoryId))
                }
            }

            is ProductEvent.OnShareClicked -> {

            }

            is ProductEvent.OnSizeSelected -> {

            }
        }
    }

    private fun loadProductDetails() {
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
                    productData = dummyProductDetails
                )
            }
        }
    }
}
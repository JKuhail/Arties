package co.uk.arties.presentation.customer.main.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.core.dummyHome
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val _state = MutableStateFlow(HomeUiState())
    val state: StateFlow<HomeUiState> = _state
        .onStart {
            loadHome()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            HomeUiState()
        )


    fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.CategoryClicked -> {
                // Handle category click event

            }

            is HomeEvent.ArtistClicked -> TODO()
            is HomeEvent.CartClicked -> TODO()
            is HomeEvent.FilterIconClicked -> TODO()
            is HomeEvent.LikeClicked -> {
                toggleLike(
                    state = _state,
                    categoryId = event.categoryId,
                    productId = event.productId
                )
            }

            is HomeEvent.NotificationIconClicked -> TODO()
            is HomeEvent.ProductClicked -> TODO()
            is HomeEvent.ProfileIconClicked -> TODO()
            is HomeEvent.SearchIconClicked -> TODO()
            is HomeEvent.SeeMoreClicked -> TODO()
        }
    }

    private fun loadHome() {
        //todo: update this to load data from the backend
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
                    homeData = dummyHome
                )
            }
        }
    }

    private fun toggleLike(
        state: MutableStateFlow<HomeUiState>,
        categoryId: Int,
        productId: Int
    ) {
        state.update { currentState ->
            currentState.copy(
                homeData = currentState.homeData?.copy(
                    homeCategories = currentState.homeData.homeCategories.map { category ->
                        if (category.id == categoryId) {
                            category.copy(
                                homeItems = category.homeItems.map { item ->
                                    if (item.id == productId) {
                                        item.copy(isLiked = !item.isLiked)
                                    } else item
                                }
                            )
                        } else category
                    }
                )
            )
        }
    }
}
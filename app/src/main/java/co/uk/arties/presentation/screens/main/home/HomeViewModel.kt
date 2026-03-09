package co.uk.arties.presentation.screens.main.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.domain.usecases.GetHomeUseCase
import co.uk.arties.domain.util.onError
import co.uk.arties.domain.util.onSuccess
import co.uk.arties.presentation.screens.main.home.state.HomeUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getHomeUseCase: GetHomeUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(HomeUiState())
    val state: StateFlow<HomeUiState> = _state
        .onStart { loadHome() }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            HomeUiState()
        )

    fun onLikeClicked(categoryId: Int, productId: Int) {
        _state.update { currentState ->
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

    private fun loadHome() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            getHomeUseCase()
                .onSuccess { home ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            homeData = home
                        )
                    }
                }
                .onError { error ->
                    _state.update { it.copy(isLoading = false, error = error) }
                }
        }
    }
}

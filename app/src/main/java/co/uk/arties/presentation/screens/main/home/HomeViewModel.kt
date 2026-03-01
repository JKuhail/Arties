package co.uk.arties.presentation.screens.main.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.core.dummyHome
import co.uk.arties.data.remote.core.responseToResult
import co.uk.arties.domain.usecases.GetHomeUseCase
import co.uk.arties.domain.util.map
import co.uk.arties.domain.util.onError
import co.uk.arties.domain.util.onSuccess
import co.uk.arties.presentation.screens.main.home.state.HomeEffect
import co.uk.arties.presentation.screens.main.home.state.HomeEffect.*
import co.uk.arties.presentation.screens.main.home.state.HomeEvent
import co.uk.arties.presentation.screens.main.home.state.HomeUiState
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

class HomeViewModel(
    private val getHomeUseCase: GetHomeUseCase
) : ViewModel() {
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

    /**
     * ✔ One-time
     * ✔ No replay
     * ✔ No duplication after rotation
     */
    private val _effect = Channel<HomeEffect>()
    val effect = _effect.receiveAsFlow()


    fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.CategoryClicked -> {
                viewModelScope.launch {
                    _effect.send(NavigateToCategory(event.categoryId))
                }
            }

            is HomeEvent.ArtistClicked -> {
                viewModelScope.launch {
                    _effect.send(NavigateToArtistProfile(event.artistId))
                }
            }

            is HomeEvent.FilterIconClicked -> {
                viewModelScope.launch {
                    _effect.send(NavigateToSearch)
                }
            }

            is HomeEvent.SearchIconClicked -> {
                viewModelScope.launch {
                    _effect.send(NavigateToSearch)
                }
            }

            is HomeEvent.LikeClicked -> {
                toggleLike(
                    state = _state,
                    categoryId = event.categoryId,
                    productId = event.productId
                )
            }

            is HomeEvent.NotificationIconClicked -> {
                viewModelScope.launch {
                    _effect.send(NavigateToNotifications)
                }
            }

            is HomeEvent.ProductClicked -> {
                viewModelScope.launch {
                    _effect.send(NavigateToProduct(event.productId))
                }
            }

            is HomeEvent.ProfileIconClicked -> {
                viewModelScope.launch {
                    _effect.send(NavigateToProfile)
                }
            }

            is HomeEvent.SeeMoreClicked -> {
                viewModelScope.launch {
                    _effect.send(NavigateToCategory(event.categoryId))
                }
            }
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
                    //_events.send(CoinListEvent.Error(error))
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
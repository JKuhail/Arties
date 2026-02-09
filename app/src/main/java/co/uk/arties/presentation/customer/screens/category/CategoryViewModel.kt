package co.uk.arties.presentation.customer.screens.category

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.presentation.customer.screens.category.state.CategoryEffect
import co.uk.arties.presentation.customer.screens.category.state.CategoryEvent
import co.uk.arties.presentation.customer.screens.category.state.CategoryUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CategoryViewModel : ViewModel() {

    private val _state: StateFlow<CategoryUiState> = MutableStateFlow(CategoryUiState())
    val state: StateFlow<CategoryUiState> = _state
        .onStart { loadCategoryDetails() }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            CategoryUiState()
        )

    private val _effect = Channel<CategoryEffect>()
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: CategoryEvent) {
        when (event) {
            is CategoryEvent.OnItemClicked -> {
                viewModelScope.launch {
                    _effect.send(CategoryEffect.NavigateToProduct(event.id))
                }
            }

            CategoryEvent.OnBackPressed -> {
                viewModelScope.launch {
                    _effect.send(CategoryEffect.NavigateBack)
                }
            }
        }
    }

    private fun loadCategoryDetails() {

    }

}
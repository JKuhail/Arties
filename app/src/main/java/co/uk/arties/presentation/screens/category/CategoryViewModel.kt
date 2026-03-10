package co.uk.arties.presentation.screens.category

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.presentation.screens.category.state.CategoryUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CategoryViewModel : ViewModel() {

    private val _state: MutableStateFlow<CategoryUiState> = MutableStateFlow(CategoryUiState())
    val state: StateFlow<CategoryUiState> = _state
        .onStart { loadCategoryDetails() }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            CategoryUiState()
        )

    private fun loadCategoryDetails() {
        // TODO: Load category details
    }
}

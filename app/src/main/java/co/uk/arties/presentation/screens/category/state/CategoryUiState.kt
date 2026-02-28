package co.uk.arties.presentation.screens.category.state

import co.uk.arties.domain.models.Category

data class CategoryUiState(
    val isLoading: Boolean = false,
    val category: Category? = null,
    val exception: Exception? = null
)
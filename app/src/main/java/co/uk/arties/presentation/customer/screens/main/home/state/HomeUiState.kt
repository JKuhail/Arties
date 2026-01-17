package co.uk.arties.presentation.customer.screens.main.home.state

import co.uk.arties.domain.models.Home

data class HomeUiState(
    val isLoading: Boolean = false,
    val homeData: Home? = null,
    val exception: Exception? = null
)

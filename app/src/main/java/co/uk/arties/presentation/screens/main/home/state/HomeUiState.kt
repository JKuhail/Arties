package co.uk.arties.presentation.screens.main.home.state

import co.uk.arties.domain.models.Home
import co.uk.arties.data.remote.core.NetworkError

data class HomeUiState(
    val isLoading: Boolean = false,
    val homeData: Home? = null,
    val error: NetworkError? = null
)
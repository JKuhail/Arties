package co.uk.arties.presentation.screens.registration.login.state

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false
)
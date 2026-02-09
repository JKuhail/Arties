package co.uk.arties.presentation.customer.screens.registration.login.state

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false
)
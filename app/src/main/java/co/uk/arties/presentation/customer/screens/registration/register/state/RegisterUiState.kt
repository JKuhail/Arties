package co.uk.arties.presentation.customer.screens.registration.register.state

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false
)
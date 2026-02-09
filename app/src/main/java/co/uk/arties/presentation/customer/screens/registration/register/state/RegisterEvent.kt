package co.uk.arties.presentation.customer.screens.registration.register.state

sealed class RegisterEvent {
    data class NameChanged(val name: String) : RegisterEvent()
    data class EmailChanged(val email: String) : RegisterEvent()
    data class PasswordChanged(val password: String) : RegisterEvent()
    object RegisterClicked : RegisterEvent()
    object GoogleLoginClicked : RegisterEvent()
    object AlreadyHaveAnAccountClicked : RegisterEvent()
}
package co.uk.arties.presentation.customer.screens.registration.login.state

sealed class LoginEvent {
    data class EmailChanged(val email: String) : LoginEvent()
    data class PasswordChanged(val password: String) : LoginEvent()
    object LoginClicked : LoginEvent()
    object GoogleLoginClicked : LoginEvent()
    object ForgotPasswordClicked : LoginEvent()
    object DontHaveAnAccountClicked : LoginEvent()
}
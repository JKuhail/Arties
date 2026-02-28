package co.uk.arties.presentation.screens.registration.login.state

sealed class LoginEffect {
    object NavigateToHome : LoginEffect()
    object NavigateToForgotPassword : LoginEffect()
    object NavigateToRegister : LoginEffect()
}
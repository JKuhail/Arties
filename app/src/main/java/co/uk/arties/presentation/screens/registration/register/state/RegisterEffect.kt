package co.uk.arties.presentation.screens.registration.register.state

sealed class RegisterEffect {
    object NavigateToHome : RegisterEffect()
    object NavigateToLogin : RegisterEffect()
}
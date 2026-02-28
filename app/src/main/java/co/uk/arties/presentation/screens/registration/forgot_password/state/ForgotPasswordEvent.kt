package co.uk.arties.presentation.screens.registration.forgot_password.state

sealed class ForgotPasswordEvent {
    data class EmailChanged(val email: String) : ForgotPasswordEvent()
    object SubmitClicked : ForgotPasswordEvent()
    object BackClicked : ForgotPasswordEvent()
}
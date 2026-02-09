package co.uk.arties.presentation.customer.screens.registration.forgot_password.state

sealed class ForgotPasswordEvent {
    data class EmailChanged(val email: String) : ForgotPasswordEvent()
    object SubmitClicked : ForgotPasswordEvent()
    object BackClicked : ForgotPasswordEvent()
}
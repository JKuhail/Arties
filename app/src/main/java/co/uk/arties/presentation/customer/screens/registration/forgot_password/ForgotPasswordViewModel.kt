package co.uk.arties.presentation.customer.screens.registration.forgot_password

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.presentation.customer.screens.registration.forgot_password.state.ForgotPasswordEffect
import co.uk.arties.presentation.customer.screens.registration.forgot_password.state.ForgotPasswordEvent
import co.uk.arties.presentation.customer.screens.registration.forgot_password.state.ForgotPasswordUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ForgotPasswordViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ForgotPasswordUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = Channel<ForgotPasswordEffect>()
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: ForgotPasswordEvent) {
        when (event) {
            is ForgotPasswordEvent.EmailChanged -> _uiState.update { it.copy(email = event.email) }
            ForgotPasswordEvent.SubmitClicked -> {
                // TODO: Handle submit
            }
            ForgotPasswordEvent.BackClicked -> {
                viewModelScope.launch {
                    _effect.send(ForgotPasswordEffect.NavigateBack)
                }
            }
        }
    }
}
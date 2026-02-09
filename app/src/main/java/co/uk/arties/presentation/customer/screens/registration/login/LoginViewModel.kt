package co.uk.arties.presentation.customer.screens.registration.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.presentation.customer.screens.registration.login.state.LoginEffect
import co.uk.arties.presentation.customer.screens.registration.login.state.LoginEvent
import co.uk.arties.presentation.customer.screens.registration.login.state.LoginUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = Channel<LoginEffect>()
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.EmailChanged -> _uiState.update { it.copy(email = event.email) }
            is LoginEvent.PasswordChanged -> _uiState.update { it.copy(password = event.password) }
            LoginEvent.LoginClicked -> {
                // TODO: Handle login
            }
            LoginEvent.GoogleLoginClicked -> {
                // TODO: Handle Google login
            }
            LoginEvent.ForgotPasswordClicked -> {
                viewModelScope.launch {
                    _effect.send(LoginEffect.NavigateToForgotPassword)
                }
            }
            LoginEvent.DontHaveAnAccountClicked -> {
                viewModelScope.launch {
                    _effect.send(LoginEffect.NavigateToRegister)
                }
            }
        }
    }
}
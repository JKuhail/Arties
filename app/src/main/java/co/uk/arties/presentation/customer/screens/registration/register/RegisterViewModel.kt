package co.uk.arties.presentation.customer.screens.registration.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.presentation.customer.screens.registration.register.state.RegisterEffect
import co.uk.arties.presentation.customer.screens.registration.register.state.RegisterEvent
import co.uk.arties.presentation.customer.screens.registration.register.state.RegisterUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RegisterViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = Channel<RegisterEffect>()
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.NameChanged -> _uiState.update { it.copy(name = event.name) }
            is RegisterEvent.EmailChanged -> _uiState.update { it.copy(email = event.email) }
            is RegisterEvent.PasswordChanged -> _uiState.update { it.copy(password = event.password) }
            RegisterEvent.RegisterClicked -> {
                // TODO: Handle register
            }
            RegisterEvent.GoogleLoginClicked -> {
                // TODO: Handle Google login
            }
            RegisterEvent.AlreadyHaveAnAccountClicked -> {
                viewModelScope.launch {
                    _effect.send(RegisterEffect.NavigateToLogin)
                }
            }
        }
    }
}
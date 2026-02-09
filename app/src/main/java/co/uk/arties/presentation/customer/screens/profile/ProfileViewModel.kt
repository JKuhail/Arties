package co.uk.arties.presentation.customer.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.presentation.customer.screens.profile.state.ProfileEffect
import co.uk.arties.presentation.customer.screens.profile.state.ProfileEvent
import co.uk.arties.presentation.customer.screens.profile.state.ProfileUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {

    private val _state = MutableStateFlow(ProfileUiState())
    val state: StateFlow<ProfileUiState> = _state
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            ProfileUiState()
        )

    private val _effect = Channel<ProfileEffect>()
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: ProfileEvent) {
        when (event) {
            ProfileEvent.OnBackClicked -> {
                viewModelScope.launch {
                    _effect.send(ProfileEffect.NavigateBack)
                }
            }
            ProfileEvent.OnEditProfileClicked -> {
                viewModelScope.launch {
                    _effect.send(ProfileEffect.NavigateToEditProfile)
                }
            }
            ProfileEvent.OnSettingsClicked -> {
                viewModelScope.launch {
                    _effect.send(ProfileEffect.NavigateToSettings)
                }
            }
            ProfileEvent.OnPasswordClicked -> {
                viewModelScope.launch {
                    _effect.send(ProfileEffect.NavigateToPassword)
                }
            }
            ProfileEvent.OnAddressesClicked -> {
                viewModelScope.launch {
                    _effect.send(ProfileEffect.NavigateToAddresses)
                }
            }
            ProfileEvent.OnOrdersClicked -> {
                viewModelScope.launch {
                    _effect.send(ProfileEffect.NavigateToOrders)
                }
            }
            ProfileEvent.OnPrivacyClicked -> {
                viewModelScope.launch {
                    _effect.send(ProfileEffect.NavigateToPrivacy)
                }
            }
            ProfileEvent.OnTermsClicked -> {
                viewModelScope.launch {
                    _effect.send(ProfileEffect.NavigateToTerms)
                }
            }
            ProfileEvent.OnAboutClicked -> {
                viewModelScope.launch {
                    _effect.send(ProfileEffect.NavigateToAbout)
                }
            }
            ProfileEvent.OnDeleteClicked -> {
                viewModelScope.launch {
                    _effect.send(ProfileEffect.NavigateToDelete)
                }
            }
            ProfileEvent.OnLogoutClicked -> {
                viewModelScope.launch {
                    _effect.send(ProfileEffect.NavigateToLogout)
                }
            }
        }
    }
}
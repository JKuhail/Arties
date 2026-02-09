package co.uk.arties.presentation.customer.screens.notifications

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.uk.arties.presentation.customer.screens.notifications.state.NotificationsEffect
import co.uk.arties.presentation.customer.screens.notifications.state.NotificationsEvent
import co.uk.arties.presentation.customer.screens.notifications.state.NotificationsUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NotificationsViewModel : ViewModel() {

    private val _state = MutableStateFlow(NotificationsUiState())
    val state: StateFlow<NotificationsUiState> = _state
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            NotificationsUiState()
        )

    private val _effect = Channel<NotificationsEffect>()
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: NotificationsEvent) {
        when (event) {
            is NotificationsEvent.OnNotificationClicked -> {
                viewModelScope.launch {
                    _effect.send(NotificationsEffect.NavigateToProduct(event.notificationId))
                }
            }
            NotificationsEvent.OnBackClicked -> {
                viewModelScope.launch {
                    _effect.send(NotificationsEffect.NavigateBack)
                }
            }
        }
    }
}
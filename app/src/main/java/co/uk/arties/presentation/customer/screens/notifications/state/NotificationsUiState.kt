package co.uk.arties.presentation.customer.screens.notifications.state

import co.uk.arties.domain.models.Notification

data class NotificationsUiState(
    val notifications: List<Notification> = emptyList(),
    val isLoading: Boolean = false
)
package co.uk.arties.presentation.screens.notifications.state

sealed class NotificationsEvent {
    data class OnNotificationClicked(val notificationId: Int) : NotificationsEvent()
    data object OnBackClicked : NotificationsEvent()
}
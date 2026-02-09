package co.uk.arties.presentation.customer.screens.notifications.state

sealed class NotificationsEffect {
    data class NavigateToProduct(val productId: Int) : NotificationsEffect()
    data object NavigateBack : NotificationsEffect()
}
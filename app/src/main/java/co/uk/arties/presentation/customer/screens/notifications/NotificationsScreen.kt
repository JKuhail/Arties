package co.uk.arties.presentation.customer.screens.notifications

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.presentation.customer.screens.notifications.components.NotificationItem
import co.uk.arties.presentation.customer.screens.notifications.state.NotificationsEvent
import co.uk.arties.presentation.customer.screens.notifications.state.NotificationsUiState
import co.uk.arties.presentation.shared.components.SecondaryAppBar
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun NotificationsScreen(
    modifier: Modifier = Modifier,
    uiState: NotificationsUiState? = null,
    onEvent: (NotificationsEvent) -> Unit = {}
) {
    Column(modifier = modifier.fillMaxSize()) {
        SecondaryAppBar(title = stringResource(R.string.notifications_screen_title)) {
            onEvent(NotificationsEvent.OnBackClicked)
        }
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(uiState?.notifications ?: emptyList()) { notification ->
                NotificationItem(notification = notification) {
                    onEvent(NotificationsEvent.OnNotificationClicked(notification.id))
                }
            }
        }
    }

}

@PreviewLightDark
@Composable
private fun NotificationsScreenPreview() {
    ArtiesTheme {
        NotificationsScreen(
            uiState = NotificationsUiState(),
            onEvent = {}
        )
    }
}

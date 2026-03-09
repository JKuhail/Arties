package co.uk.arties.presentation.screens.notifications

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
import co.uk.arties.presentation.screens.notifications.components.NotificationItem
import co.uk.arties.presentation.screens.notifications.state.NotificationsUiState
import co.uk.arties.presentation.shared.components.SecondaryAppBar
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun NotificationsScreen(
    modifier: Modifier = Modifier,
    uiState: NotificationsUiState,
    onBackClicked: () -> Unit = {},
    onNotificationClicked: (Int) -> Unit = {}
) {
    Column(modifier = modifier.fillMaxSize()) {
        SecondaryAppBar(
            title = stringResource(R.string.notifications_screen_title),
            onBackClick = onBackClicked
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(uiState.notifications) { notification ->
                NotificationItem(
                    notification = notification,
                    onClick = { onNotificationClicked(notification.id) }
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun NotificationsScreenPreview() {
    ArtiesTheme {
        NotificationsScreen(
            uiState = NotificationsUiState()
        )
    }
}

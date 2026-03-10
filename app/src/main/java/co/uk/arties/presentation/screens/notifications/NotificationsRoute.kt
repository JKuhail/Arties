package co.uk.arties.presentation.screens.notifications

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun NotificationsRoute(
    navController: NavController,
    viewModel: NotificationsViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    NotificationsScreen(
        uiState = state,
        onBackClicked = { navController.popBackStack() },
        onNotificationClicked = { navController.navigate(NavRoutes.ProductDetails.route) }
    )
}

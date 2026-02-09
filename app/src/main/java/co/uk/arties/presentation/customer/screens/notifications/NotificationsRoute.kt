package co.uk.arties.presentation.customer.screens.notifications

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.customer.screens.notifications.state.NotificationsEffect
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun NotificationsRoute(
    navController: NavController,
    viewModel: NotificationsViewModel = koinViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is NotificationsEffect.NavigateToProduct -> {
                    navController.navigate(NavRoutes.Customer.ProductDetails.route)
                }
                NotificationsEffect.NavigateBack -> {
                    navController.popBackStack()
                }
            }
        }
    }

    NotificationsScreen(
        uiState = state,
        onEvent = viewModel::onEvent
    )
}
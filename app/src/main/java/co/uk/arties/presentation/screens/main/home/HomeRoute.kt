package co.uk.arties.presentation.screens.main.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.screens.main.home.state.HomeEffect
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeRoute(
    navController: NavController,
    viewModel: HomeViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is HomeEffect.NavigateToProfile -> {
                    navController.navigate(NavRoutes.Profile.route)
                }

                is HomeEffect.NavigateToCategory -> {
                    navController.navigate(NavRoutes.Category.route)
                }

                is HomeEffect.NavigateToProduct -> {
                    navController.navigate(NavRoutes.ProductDetails.route)
                }

                is HomeEffect.NavigateToSearch -> {
                    navController.navigate(NavRoutes.Search.route)
                }

                HomeEffect.NavigateToNotifications -> {
                    navController.navigate(NavRoutes.Notifications.route)
                }

                is HomeEffect.NavigateToArtistProfile -> {
                    navController.navigate(NavRoutes.ArtistProfile.route)
                }
            }
        }
    }

    HomeScreen(
        state = state,
        onEvent = viewModel::onEvent
    )
}
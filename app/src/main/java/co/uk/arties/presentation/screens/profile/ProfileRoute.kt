package co.uk.arties.presentation.screens.profile

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.screens.profile.state.ProfileEffect
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun ProfileRoute(
    navController: NavController,
    viewModel: ProfileViewModel = koinViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                ProfileEffect.NavigateBack -> navController.popBackStack()
                ProfileEffect.NavigateToEditProfile -> navController.navigate(NavRoutes.EditProfile.route)
                ProfileEffect.NavigateToSettings -> navController.navigate(NavRoutes.Settings.route)
                ProfileEffect.NavigateToPassword -> navController.navigate(NavRoutes.Password.route)
                ProfileEffect.NavigateToAddresses -> navController.navigate(NavRoutes.Addresses.route)
                ProfileEffect.NavigateToOrders -> navController.navigate(NavRoutes.Orders.route)
                ProfileEffect.NavigateToPrivacy -> navController.navigate(NavRoutes.Privacy.route)
                ProfileEffect.NavigateToTerms -> navController.navigate(NavRoutes.Terms.route)
                ProfileEffect.NavigateToAbout -> navController.navigate(NavRoutes.About.route)
                ProfileEffect.NavigateToDelete -> navController.navigate(NavRoutes.Delete.route)
                ProfileEffect.NavigateToLogout -> navController.navigate(NavRoutes.Logout.route)
            }
        }
    }

    ProfileScreen(
        uiState = state,
        onEvent = viewModel::onEvent
    )
}
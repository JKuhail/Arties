package co.uk.arties.presentation.customer.screens.profile

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.customer.screens.profile.state.ProfileEffect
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
                ProfileEffect.NavigateToEditProfile -> navController.navigate(NavRoutes.Customer.EditProfile.route)
                ProfileEffect.NavigateToSettings -> navController.navigate(NavRoutes.Customer.Settings.route)
                ProfileEffect.NavigateToPassword -> navController.navigate(NavRoutes.Customer.Password.route)
                ProfileEffect.NavigateToAddresses -> navController.navigate(NavRoutes.Customer.Addresses.route)
                ProfileEffect.NavigateToOrders -> navController.navigate(NavRoutes.Customer.Orders.route)
                ProfileEffect.NavigateToPrivacy -> navController.navigate(NavRoutes.Customer.Privacy.route)
                ProfileEffect.NavigateToTerms -> navController.navigate(NavRoutes.Customer.Terms.route)
                ProfileEffect.NavigateToAbout -> navController.navigate(NavRoutes.Customer.About.route)
                ProfileEffect.NavigateToDelete -> navController.navigate(NavRoutes.Customer.Delete.route)
                ProfileEffect.NavigateToLogout -> navController.navigate(NavRoutes.Customer.Logout.route)
            }
        }
    }

    ProfileScreen(
        uiState = state,
        onEvent = viewModel::onEvent
    )
}
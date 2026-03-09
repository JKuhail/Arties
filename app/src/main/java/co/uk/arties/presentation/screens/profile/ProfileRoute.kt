package co.uk.arties.presentation.screens.profile

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun ProfileRoute(
    navController: NavController,
    viewModel: ProfileViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    ProfileScreen(
        uiState = state,
        onBackClicked = { navController.popBackStack() },
        onEditProfileClicked = { navController.navigate(NavRoutes.EditProfile.route) },
        onSettingsClicked = { navController.navigate(NavRoutes.Settings.route) },
        onPasswordClicked = { navController.navigate(NavRoutes.Password.route) },
        onAddressesClicked = { navController.navigate(NavRoutes.Addresses.route) },
        onOrdersClicked = { navController.navigate(NavRoutes.Orders.route) },
        onPrivacyClicked = { navController.navigate(NavRoutes.Privacy.route) },
        onTermsClicked = { navController.navigate(NavRoutes.Terms.route) },
        onAboutClicked = { navController.navigate(NavRoutes.About.route) },
        onDeleteClicked = { navController.navigate(NavRoutes.Delete.route) },
        onLogoutClicked = { navController.navigate(NavRoutes.Logout.route) }
    )
}

package co.uk.arties.presentation.screens.registration.login

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun LoginRoute(
    navController: NavController,
    viewModel: LoginViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LoginScreen(
        uiState = uiState,
        onEmailChanged = viewModel::onEmailChanged,
        onPasswordChanged = viewModel::onPasswordChanged,
        onLoginClicked = viewModel::onLoginClicked,
        onGoogleLoginClicked = viewModel::onGoogleLoginClicked,
        onForgotPasswordClicked = { navController.navigate(NavRoutes.ForgotPassword.route) },
        onRegisterClicked = { navController.navigate(NavRoutes.Register.route) }
    )
}

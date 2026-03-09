package co.uk.arties.presentation.screens.registration.register

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun RegisterRoute(
    navController: NavController,
    viewModel: RegisterViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RegisterScreen(
        uiState = uiState,
        onNameChanged = viewModel::onNameChanged,
        onEmailChanged = viewModel::onEmailChanged,
        onPasswordChanged = viewModel::onPasswordChanged,
        onRegisterClicked = viewModel::onRegisterClicked,
        onGoogleLoginClicked = viewModel::onGoogleLoginClicked,
        onLoginClicked = { 
            navController.navigate(NavRoutes.Login.route) {
                popUpTo(NavRoutes.Register.route) { inclusive = true }
            }
        }
    )
}

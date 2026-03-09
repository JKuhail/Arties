package co.uk.arties.presentation.screens.registration.forgot_password

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import org.koin.androidx.compose.koinViewModel

@Composable
fun ForgotPasswordRoute(
    navController: NavController,
    viewModel: ForgotPasswordViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ForgotPasswordScreen(
        uiState = uiState,
        onEmailChanged = viewModel::onEmailChanged,
        onSubmitClicked = viewModel::onSubmitClicked,
        onBackClicked = { navController.popBackStack() }
    )
}

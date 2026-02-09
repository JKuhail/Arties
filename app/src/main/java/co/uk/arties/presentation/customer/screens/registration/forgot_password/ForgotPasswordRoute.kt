package co.uk.arties.presentation.customer.screens.registration.forgot_password

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.customer.screens.registration.forgot_password.state.ForgotPasswordEffect
import org.koin.androidx.compose.koinViewModel

@Composable
fun ForgotPasswordRoute(
    navController: NavController,
    viewModel: ForgotPasswordViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                ForgotPasswordEffect.NavigateBack -> {
                    navController.popBackStack()
                }
            }
        }
    }

    ForgotPasswordScreen(
        uiState = uiState,
        onEvent = viewModel::onEvent
    )
}
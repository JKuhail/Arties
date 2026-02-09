package co.uk.arties.presentation.customer.screens.registration.login

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.customer.screens.registration.login.state.LoginEffect
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun LoginRoute(
    navController: NavController,
    viewModel: LoginViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                LoginEffect.NavigateToHome -> {
                    navController.navigate(NavRoutes.Customer.Home.route) {
                        popUpTo(NavRoutes.Login.route) { inclusive = true }
                    }
                }

                LoginEffect.NavigateToForgotPassword -> {
                    navController.navigate(NavRoutes.ForgotPassword.route)
                }

                LoginEffect.NavigateToRegister -> {
                    navController.navigate(NavRoutes.Register.route)
                }
            }
        }
    }

    LoginScreen(
        uiState = uiState,
        onEvent = viewModel::onEvent
    )
}
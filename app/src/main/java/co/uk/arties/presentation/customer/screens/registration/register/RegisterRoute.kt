package co.uk.arties.presentation.customer.screens.registration.register

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.customer.screens.registration.register.state.RegisterEffect
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun RegisterRoute(
    navController: NavController,
    viewModel: RegisterViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                RegisterEffect.NavigateToHome -> {
                    navController.navigate(NavRoutes.Customer.Home.route) {
                        popUpTo(NavRoutes.Register.route) { inclusive = true }
                    }
                }

                RegisterEffect.NavigateToLogin -> {
                    navController.navigate(NavRoutes.Login.route) {
                        popUpTo(NavRoutes.Register.route) { inclusive = true }
                    }
                }
            }
        }
    }

    RegisterScreen(
        uiState = uiState,
        onEvent = viewModel::onEvent
    )
}
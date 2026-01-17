package co.uk.arties.presentation.customer.screens.main.cart

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.customer.screens.main.cart.state.CartEffect
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun CartRoute(
    navController: NavController,
    viewModel: CartViewModel = koinViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                CartEffect.NavigateToCheckout -> {
                    navController.navigate(NavRoutes.Customer.Checkout.route)
                }

                is CartEffect.NavigateToProduct -> {
                    navController.navigate(NavRoutes.Customer.ProductDetails.route)
                }
            }
        }
    }

    CartScreen(
        cartUiState = state,
        onEvent = viewModel::onEvent
    )
}
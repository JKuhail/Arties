package co.uk.arties.presentation.screens.main.cart

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun CartRoute(
    navController: NavController,
    viewModel: CartViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    CartScreen(
        cartUiState = state,
        onProductClicked = { navController.navigate(NavRoutes.ProductDetails.route) },
        onQuantityIncreased = viewModel::onQuantityIncreased,
        onQuantityDecreased = viewModel::onQuantityDecreased,
        onCheckoutClicked = { navController.navigate(NavRoutes.Checkout.route) }
    )
}

package co.uk.arties.presentation.customer.screens.main.wishlist

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.customer.screens.main.wishlist.state.WishlistEffect
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun WishlistRoute(
    navController: NavController,
    viewModel: WishlistViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is WishlistEffect.NavigateToProduct -> {
                    navController.navigate(NavRoutes.Customer.ProductDetails.route)
                }
            }
        }
    }
    WishlistScreen(
        state = state,
        onEvent = viewModel::onEvent
    )
}
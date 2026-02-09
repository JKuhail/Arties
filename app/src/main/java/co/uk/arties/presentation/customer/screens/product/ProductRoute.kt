package co.uk.arties.presentation.customer.screens.product

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.customer.screens.product.state.ProductEffect
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun ProductRoute(
    navController: NavController,
    viewModel: ProductViewModel = koinViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is ProductEffect.NavigateToArtist -> {
                    navController.navigate(NavRoutes.Customer.ArtistProfile.route)
                }

                ProductEffect.NavigateBack -> {
                    navController.popBackStack()
                }

                is ProductEffect.NavigateToCheckout -> {
                    navController.navigate(NavRoutes.Customer.Checkout.route)
                }

                is ProductEffect.NavigateToImage -> {
                    // TODO: Add navigation to image
                }

                is ProductEffect.NavigateToProduct -> {
                    navController.navigate(NavRoutes.Customer.ProductDetails.route)
                }

                is ProductEffect.NavigateToReviews -> {
                    // TODO: Add navigation to reviews
                }

                is ProductEffect.NavigateToCategory -> {
                    navController.navigate(NavRoutes.Customer.Category.route)
                }
            }
        }
    }

    ProductScreen(
        uiState = state,
        onEvent = viewModel::onEvent
    )
}
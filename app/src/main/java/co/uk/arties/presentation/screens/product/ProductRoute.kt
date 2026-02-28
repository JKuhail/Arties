package co.uk.arties.presentation.screens.product

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.screens.product.state.ProductEffect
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
                    navController.navigate(NavRoutes.ArtistProfile.route)
                }

                ProductEffect.NavigateBack -> {
                    navController.popBackStack()
                }

                is ProductEffect.NavigateToCheckout -> {
                    //todo: check if the user is logged in before navigating to checkout
                    navController.navigate(NavRoutes.Login.route)
                }

                is ProductEffect.NavigateToImage -> {
                    // TODO: Add navigation to image
                }

                is ProductEffect.NavigateToProduct -> {
                    navController.navigate(NavRoutes.ProductDetails.route)
                }

                is ProductEffect.NavigateToReviews -> {
                    // TODO: Add navigation to reviews
                }

                is ProductEffect.NavigateToCategory -> {
                    navController.navigate(NavRoutes.Category.route)
                }
            }
        }
    }

    ProductScreen(
        uiState = state,
        onEvent = viewModel::onEvent
    )
}
package co.uk.arties.presentation.screens.product

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun ProductRoute(
    navController: NavController,
    viewModel: ProductViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    ProductScreen(
        uiState = state,
        onBackClicked = { navController.popBackStack() },
        onLikeClicked = { /* TODO: Implement like */ },
        onShareClicked = { /* TODO: Implement share */ },
        onReviewsClicked = { /* TODO: Navigate to reviews */ },
        onArtistClicked = { navController.navigate(NavRoutes.ArtistProfile.route) },
        onFollowClicked = { /* TODO: Implement follow */ },
        onQuantityChanged = viewModel::onQuantityChanged,
        onImageClicked = { /* TODO: Navigate to image */ },
        onBuyNowClicked = { /* TODO: Check login then navigate to checkout */ },
        onAddToCartClicked = { /* TODO: Add to cart */ },
        onRelatedProductClicked = { navController.navigate(NavRoutes.ProductDetails.route) }
    )
}

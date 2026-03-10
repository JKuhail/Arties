package co.uk.arties.presentation.screens.main.wishlist

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun WishlistRoute(
    navController: NavController,
    viewModel: WishlistViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    WishlistScreen(
        state = state,
        onItemClicked = { navController.navigate(NavRoutes.ProductDetails.route) },
        onItemRemoved = viewModel::onItemRemoved
    )
}

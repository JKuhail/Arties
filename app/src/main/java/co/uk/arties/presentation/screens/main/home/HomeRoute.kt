package co.uk.arties.presentation.screens.main.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeRoute(
    navController: NavController,
    viewModel: HomeViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    HomeScreen(
        state = state,
        onSearchClicked = { navController.navigate(NavRoutes.Search.route) },
        onFilterClicked = { navController.navigate(NavRoutes.Search.route) },
        onNotificationClicked = { navController.navigate(NavRoutes.Notifications.route) },
        onProfileClicked = { navController.navigate(NavRoutes.Profile.route) },
        onArtistClicked = { artistId ->
            navController.navigate(NavRoutes.ArtistProfile.route)
        },
        onCategoryClicked = { navController.navigate(NavRoutes.Category.route) },
        onProductClicked = { navController.navigate(NavRoutes.ProductDetails.route) },
        onLikeClicked = { categoryId, productId ->
            viewModel.onLikeClicked(categoryId, productId)
        },
        onSeeMoreClicked = { navController.navigate(NavRoutes.Category.route) }
    )
}

package co.uk.arties.presentation.screens.main.feed

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun FeedRoute(
    viewModel: FeedViewModel = koinViewModel(),
    navController: NavController
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    FeedScreen(
        state = state,
        onArtistClicked = { navController.navigate(NavRoutes.ArtistProfile.route) },
        onItemClicked = { navController.navigate(NavRoutes.ProductDetails.route) },
        onLikeClicked = { /* TODO: Implement like functionality */ }
    )
}

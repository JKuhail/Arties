package co.uk.arties.presentation.screens.main.feed

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.screens.main.feed.state.FeedEffect
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun FeedRoute(
    viewModel: FeedViewModel = koinViewModel(),
    navController: NavController
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when(effect) {
                is FeedEffect.NavigateToProduct -> {
                    navController.navigate(NavRoutes.ProductDetails.route)
                }
                is FeedEffect.NavigateToArtist -> {
                    navController.navigate(NavRoutes.ArtistProfile.route)
                }
            }
        }
    }

    FeedScreen(
        state = state,
        onEvent = viewModel::onEvent
    )
}
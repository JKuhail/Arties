package co.uk.arties.presentation.screens.search

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun SearchRoute(
    navController: NavController,
    viewModel: SearchViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    SearchScreen(
        uiState = state,
        onSearchQueryChanged = viewModel::onSearchQueryChanged,
        onProductClicked = { navController.navigate(NavRoutes.ProductDetails.route) }
    )
}

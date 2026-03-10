package co.uk.arties.presentation.screens.category

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun CategoryRoute(
    navController: NavController,
    viewModel: CategoryViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    CategoryScreen(
        uiState = state,
        onBackPressed = { navController.popBackStack() },
        onItemClicked = { navController.navigate(NavRoutes.ProductDetails.route) }
    )
}

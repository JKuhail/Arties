package co.uk.arties.presentation.customer.screens.category

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import co.uk.arties.presentation.customer.screens.category.state.CategoryEffect
import co.uk.arties.presentation.navigation.NavRoutes
import org.koin.androidx.compose.koinViewModel

@Composable
fun CategoryRoute(
    navController: NavController,
    viewModel: CategoryViewModel = koinViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is CategoryEffect.NavigateToProduct -> {
                    navController.navigate(NavRoutes.Customer.ProductDetails.route)
                }

                CategoryEffect.NavigateBack -> {
                    navController.popBackStack()
                }
            }
        }
    }

    CategoryScreen(
        uiState = state,
        onEvent = viewModel::onEvent
    )
}
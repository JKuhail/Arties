package co.uk.arties.presentation.customer.screens.category

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.core.dummyProduct
import co.uk.arties.domain.models.Category
import co.uk.arties.presentation.customer.screens.category.state.CategoryEvent
import co.uk.arties.presentation.customer.screens.category.state.CategoryUiState
import co.uk.arties.presentation.shared.components.ProductItem
import co.uk.arties.presentation.shared.components.SecondaryAppBar
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun CategoryScreen(
    modifier: Modifier = Modifier,
    uiState: CategoryUiState? = null,
    onEvent: (CategoryEvent) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        SecondaryAppBar(title = uiState?.category?.title ?: "") {
            onEvent(CategoryEvent.OnBackPressed)
        }

        LazyVerticalGrid(
            modifier = Modifier
                .fillMaxSize(),
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(
                vertical = 16.dp,
                horizontal = 16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                items = uiState?.category?.products ?: emptyList(),
            ) { product ->
                ProductItem(product = product) {
                    onEvent(CategoryEvent.OnItemClicked(product.id))
                }
            }

        }
    }
}

@PreviewLightDark
@Composable
private fun CategoryScreenPreview() {
    ArtiesTheme {
        CategoryScreen(
            uiState = CategoryUiState(
                isLoading = false,
                category = Category(
                    id = 1,
                    title = "Shirts",
                    description = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua",
                    image = R.drawable.dummy_shirt,
                    products = listOf(dummyProduct, dummyProduct, dummyProduct, dummyProduct)
                )
            )
        )
    }
}
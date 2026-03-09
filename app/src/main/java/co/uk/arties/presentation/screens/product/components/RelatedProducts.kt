package co.uk.arties.presentation.screens.product.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.core.dummyHomeCategory
import co.uk.arties.domain.models.HomeItem
import co.uk.arties.presentation.shared.components.ProductItem
import co.uk.arties.ui.theme.ArtiesTheme
import co.uk.arties.utils.clickable

@Composable
fun RelatedProducts(
    modifier: Modifier = Modifier,
    products: List<HomeItem> = emptyList(),
    onProductClicked: (Int) -> Unit = {}
) {
    Column(modifier = modifier.fillMaxWidth().padding(vertical = 16.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.product_related_products),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                modifier = Modifier.clickable { },
                text = stringResource(R.string.home_see_more),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        Spacer(modifier = Modifier.padding(vertical = 4.dp))
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(items = products, key = { it.id }) { product ->
                ProductItem(
                    backgroundColor = MaterialTheme.colorScheme.background,
                    product = product,
                    onProductClicked = { productId -> },
                    onLikeClicked = { productId -> }
                )
            }
        }
    }
}

@Preview
@Composable
private fun RelatedProductsPreview() {
    ArtiesTheme {
        RelatedProducts(
            products = dummyHomeCategory.homeItems
        )
    }
}
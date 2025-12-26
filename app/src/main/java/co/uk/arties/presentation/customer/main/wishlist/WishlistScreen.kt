package co.uk.arties.presentation.customer.main.wishlist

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
import co.uk.arties.core.dummyWishlistUiState
import co.uk.arties.presentation.customer.main.feed.components.FeedItem
import co.uk.arties.presentation.shared.components.ProductItem
import co.uk.arties.presentation.shared.components.SecondaryAppBar
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun WishlistScreen(
    modifier: Modifier = Modifier,
    wishlistUiState: WishlistUiState? = dummyWishlistUiState,
    onEvent: (WishlistEvent) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        SecondaryAppBar(title = R.string.home_nav_wishlist)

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
                items = wishlistUiState?.wishlistData ?: emptyList(),
            ) {
                ProductItem(product = it.copy(isLiked = true))
            }

        }
    }

}

@PreviewLightDark
@Composable
private fun WishlistScreenPreview() {
    ArtiesTheme {
        WishlistScreen()
    }
}
package co.uk.arties.presentation.customer.main.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.core.dummyArtistsHomeCategory
import co.uk.arties.core.dummyHomeCategories
import co.uk.arties.core.dummyHomeCategory
import co.uk.arties.core.dummyHomeUiState
import co.uk.arties.presentation.customer.main.home.components.AppBar
import co.uk.arties.presentation.customer.main.home.components.ArtistItem
import co.uk.arties.presentation.customer.main.home.components.CategoryItem
import co.uk.arties.presentation.customer.main.home.components.HomeHorizontalList
import co.uk.arties.presentation.shared.components.ProductItem
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    state: HomeUiState? = dummyHomeUiState,
    onEvent: (HomeEvent) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        AppBar(
            uiState = state,
            onEvent = onEvent
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            item {
                HomeHorizontalList(homeCategory = dummyArtistsHomeCategory) {
                    ArtistItem(artist = it) { id ->
                        onEvent(HomeEvent.ArtistClicked(id))
                    }
                }
            }
            item {
                Spacer(modifier = Modifier.padding(vertical = 16.dp))
            }
            item {
                HomeHorizontalList(homeCategory = dummyHomeCategories) {
                    CategoryItem(category = it) { id ->
                        onEvent(HomeEvent.CategoryClicked(id))
                    }
                }
            }
            item {
                Spacer(modifier = Modifier.padding(vertical = 16.dp))

            }
            item {
                HomeHorizontalList(homeCategory = dummyHomeCategory) {
                    ProductItem(
                        product = it,
                        onProductClicked = { id ->
                            onEvent(HomeEvent.ProductClicked(id))
                        },
                        onLikeClicked = { id ->
                            onEvent(HomeEvent.LikeClicked(id))
                        }
                    )
                }
            }
            item {
                Spacer(modifier = Modifier.padding(vertical = 16.dp))

            }
            item {
                HomeHorizontalList(homeCategory = dummyHomeCategory) {
                    ProductItem(
                        product = it,
                        onProductClicked = { id ->
                            onEvent(HomeEvent.ProductClicked(id))
                        },
                        onLikeClicked = { id ->
                            onEvent(HomeEvent.LikeClicked(id))
                        }
                    )
                }
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun HomeScreenPreview() {
    ArtiesTheme {
        HomeScreen()
    }
}
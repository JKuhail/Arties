package co.uk.arties.presentation.screens.main.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.core.dummyArtistsHomeCategory
import co.uk.arties.core.dummyHomeCategories
import co.uk.arties.core.dummyHomeUiState
import co.uk.arties.domain.models.HomeCategory
import co.uk.arties.presentation.screens.main.home.components.AppBar
import co.uk.arties.presentation.screens.main.home.components.ArtistItem
import co.uk.arties.presentation.screens.main.home.components.CategoryItem
import co.uk.arties.presentation.screens.main.home.components.HomeHorizontalList
import co.uk.arties.presentation.screens.main.home.state.HomeEvent
import co.uk.arties.presentation.screens.main.home.state.HomeUiState
import co.uk.arties.presentation.shared.components.ProductItem
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    state: HomeUiState?,
    onEvent: (HomeEvent) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        AppBar(
            showAppTitleAndIcons = true,
            onSearchClicked = { onEvent(HomeEvent.SearchIconClicked) },
            onFilterClicked = { onEvent(HomeEvent.FilterIconClicked) },
            onNotificationIconClicked = { onEvent(HomeEvent.NotificationIconClicked) },
            onProfileIconClicked = { onEvent(HomeEvent.ProfileIconClicked) }
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                HomeHorizontalList(
                    homeCategory = HomeCategory(
                        title = "Featured Artists",
                        id = 0,
                        homeItems = state?.homeData?.featuredArtists ?: emptyList()
                    )
                ) {
                    ArtistItem(artist = it) { id ->
                        onEvent(HomeEvent.ArtistClicked(id))
                    }
                }
            }
            item {
                HomeHorizontalList(
                    homeCategory = HomeCategory(
                        title = "Featured Categories",
                        id = 0,
                        homeItems = state?.homeData?.featuredCategories ?: emptyList()
                    )
                ) {
                    CategoryItem(category = it) { id ->
                        onEvent(HomeEvent.CategoryClicked(id))
                    }
                }
            }
            items(
                items = state?.homeData?.homeCategories ?: emptyList(),
            ) { category ->
                HomeHorizontalList(homeCategory = category) { product ->
                    ProductItem(
                        product = product,
                        onProductClicked = { productId ->
                            onEvent(HomeEvent.ProductClicked(productId))
                        },
                        onLikeClicked = { productId ->
                            onEvent(
                                HomeEvent.LikeClicked(
                                    categoryId = category.id,
                                    productId = productId
                                )
                            )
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
        HomeScreen(
            state = dummyHomeUiState
        )
    }
}
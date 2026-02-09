package co.uk.arties.presentation.customer.screens.search

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import co.uk.arties.presentation.customer.screens.main.home.components.AppBar
import co.uk.arties.presentation.customer.screens.search.state.SearchEvent
import co.uk.arties.presentation.customer.screens.search.state.SearchUiState
import co.uk.arties.presentation.shared.components.ProductItem
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun SearchScreen(
    modifier: Modifier = Modifier,
    uiState: SearchUiState? = null,
    onEvent: (SearchEvent) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        AppBar(
            textFieldEnabled = true,
            searchQuery = uiState?.searchQuery ?: "",
            onSearchQueryChanged = { onEvent(SearchEvent.OnSearchQueryChanged(it)) }
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(uiState?.searchResults ?: emptyList()) { product ->
                ProductItem(product = product) {
                    onEvent(SearchEvent.OnProductClicked(product.id))
                }
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun SearchScreenPreview() {
    ArtiesTheme() {
        SearchScreen(
            uiState = SearchUiState(),
            onEvent = {}
        )
    }
}

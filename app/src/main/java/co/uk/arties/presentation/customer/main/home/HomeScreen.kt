package co.uk.arties.presentation.customer.main.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import co.uk.arties.core.dummyHomeUiState
import co.uk.arties.presentation.customer.main.home.components.AppBar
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

    }
}

@PreviewLightDark
@Composable
private fun HomeScreenPreview() {
    ArtiesTheme {
        HomeScreen()
    }
}
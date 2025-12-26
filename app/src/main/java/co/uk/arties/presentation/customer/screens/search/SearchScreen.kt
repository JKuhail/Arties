package co.uk.arties.presentation.customer.screens.search

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import co.uk.arties.presentation.customer.screens.main.home.components.AppBar
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun SearchScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        AppBar(
            textFieldEnabled = true
        )
    }
}

@PreviewLightDark
@Composable
private fun SearchScreenPreview() {
    ArtiesTheme() {
        SearchScreen()
    }
}
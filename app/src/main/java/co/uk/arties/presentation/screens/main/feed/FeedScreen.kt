package co.uk.arties.presentation.screens.main.feed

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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.core.dummyFeedUiState
import co.uk.arties.presentation.screens.main.feed.components.FeedItem
import co.uk.arties.presentation.screens.main.feed.state.FeedUiState
import co.uk.arties.presentation.shared.components.SecondaryAppBar
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun FeedScreen(
    modifier: Modifier = Modifier,
    state: FeedUiState,
    onArtistClicked: (String) -> Unit = {},
    onItemClicked: (String) -> Unit = {},
    onLikeClicked: (String) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        SecondaryAppBar(title = stringResource(R.string.home_nav_feed))

        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            contentPadding = PaddingValues(
                vertical = 16.dp,
                horizontal = 16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(state.feedData ?: emptyList()) { feed ->
                FeedItem(
                    feed = feed,
                    onArtistClicked = onArtistClicked,
                    onItemClicked = onItemClicked,
                    onLikeClicked = onLikeClicked
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun FeedScreenPreview() {
    ArtiesTheme {
        FeedScreen(
            state = dummyFeedUiState
        )
    }
}

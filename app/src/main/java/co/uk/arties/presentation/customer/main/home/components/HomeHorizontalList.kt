package co.uk.arties.presentation.customer.main.home.components

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.core.dummyArtist
import co.uk.arties.presentation.customer.main.home.HomeEvent
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun <T> HomeHorizontalList(
    modifier: Modifier = Modifier,
    @StringRes title: Int,
    list: List<T>,
    onEvent: (HomeEvent) -> Unit = {},
    composable: @Composable (T) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(title),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                modifier = Modifier
                    .clickable { onEvent(HomeEvent.SeeMoreClicked) }
                    .padding(8.dp),
                text = stringResource(R.string.home_see_more),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        Spacer(modifier = Modifier.padding(vertical = 8.dp))
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(list) { item ->
                composable(item)
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun HomeHorizontalListPreview() {
    ArtiesTheme {
        HomeHorizontalList(
            title = R.string.home_featured_artists,
            list = listOf(
                dummyArtist,
                dummyArtist,
                dummyArtist,
                dummyArtist,
                dummyArtist,
                dummyArtist
            )
        ) {
            ArtistItem(artist = it)
        }
    }
}
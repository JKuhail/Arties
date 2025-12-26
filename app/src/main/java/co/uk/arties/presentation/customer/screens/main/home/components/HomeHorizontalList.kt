package co.uk.arties.presentation.customer.screens.main.home.components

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
import co.uk.arties.core.dummyArtistsHomeCategory
import co.uk.arties.domain.models.HomeCategory
import co.uk.arties.domain.models.HomeItem
import co.uk.arties.presentation.customer.screens.main.home.HomeEvent
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun HomeHorizontalList(
    modifier: Modifier = Modifier,
    homeCategory: HomeCategory,
    onEvent: (HomeEvent) -> Unit = {},
    composable: @Composable (item: HomeItem) -> Unit = {}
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
                text = homeCategory.title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                modifier = Modifier
                    .clickable { onEvent(HomeEvent.SeeMoreClicked(homeCategory.id)) }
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
            items(items = homeCategory.homeItems, key = { it.id }) { item ->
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
            homeCategory = dummyArtistsHomeCategory
        ) {
            ArtistItem(artist = it)
        }
    }
}
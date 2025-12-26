package co.uk.arties.presentation.customer.screens.main.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.core.dummyArtist
import co.uk.arties.domain.models.Artist
import co.uk.arties.domain.models.HomeItem
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun ArtistItem(
    modifier: Modifier = Modifier,
    artist: HomeItem,
    onClick: (id: Int) -> Unit = {}
) {
    Column(
        modifier = modifier
            .width(90.dp)
            .background(MaterialTheme.colorScheme.background)
            .clickable { onClick(artist.id) },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            modifier = Modifier
                .size(90.dp)
                .clip(RoundedCornerShape(100.dp)),
            painter = painterResource(id = artist.image),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.size(4.dp))
        Text(
            text = artist.title,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@PreviewLightDark
@Composable
private fun ArtistItemPreview() {
    ArtiesTheme {
        ArtistItem(
            artist = dummyArtist
        )
    }
}
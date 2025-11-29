package co.uk.arties.presentation.customer.main.feed.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.core.dummyFeed
import co.uk.arties.domain.models.Feed
import co.uk.arties.presentation.customer.main.feed.FeedEvent
import co.uk.arties.ui.theme.ArtiesTheme

//todo: Make the images dynamic

@Composable
fun FeedItem(
    modifier: Modifier = Modifier,
    feed: Feed? = dummyFeed,
    onEvent: (FeedEvent) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .clickable { onEvent(FeedEvent.OnItemClicked(feed?.id ?: "")) }
            .padding(8.dp)


    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .clip(MaterialTheme.shapes.large)
                    .clickable { onEvent(FeedEvent.OnArtistClicked(feed?.artistId ?: "")) }
                    .padding(end = 8.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.dummy_artist_pic),
                    contentDescription = null,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = feed?.artistName ?: "",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }

            Icon(
                modifier = Modifier
                    .size(18.dp)
                    .clip(CircleShape)
                    .clickable { onEvent(FeedEvent.OnOptionsClicked(feed?.id ?: "")) }
                    .align(Alignment.CenterEnd),
                painter = painterResource(R.drawable.ic_more),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface
            )

        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = feed?.content ?: "",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Start
        )

        Spacer(modifier = Modifier.height(8.dp))

        Image(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(150.dp, 350.dp)
                .clip(MaterialTheme.shapes.large),
            painter = painterResource(id = R.drawable.dummy_product_image),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier
                    .clip(MaterialTheme.shapes.large)
                    .clickable { onEvent(FeedEvent.OnUpvoteClicked(feed?.id ?: "")) }
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    modifier = Modifier
                        .size(32.dp),
                    painter = painterResource(R.drawable.ic_arrow_up),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = feed?.upvote.toString(),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Start
                )
            }

            Row(
                modifier = Modifier
                    .clip(MaterialTheme.shapes.large)
                    .clickable { onEvent(FeedEvent.OnDownvoteClicked(feed?.id ?: "")) }
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    modifier = Modifier
                        .size(32.dp),
                    painter = painterResource(R.drawable.ic_arrow_down),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = feed?.downvote.toString(),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Start
                )
            }
        }
    }

}

@PreviewLightDark
@Composable
private fun FeedItemPreview() {
    ArtiesTheme {
        FeedItem()
    }
}
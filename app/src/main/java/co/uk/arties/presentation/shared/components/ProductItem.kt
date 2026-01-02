package co.uk.arties.presentation.shared.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.core.dummyProduct
import co.uk.arties.utils.clickable
import co.uk.arties.domain.models.HomeItem
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun ProductItem(
    modifier: Modifier = Modifier,
    product: HomeItem,
    backgroundColor: Color = MaterialTheme.colorScheme.surfaceContainer,
    onProductClicked: (id: Int) -> Unit = {},
    onLikeClicked: (productId: Int) -> Unit = { }
) {
    Column(
        modifier = modifier
            .width(width = 180.dp)
            .background(
                color = backgroundColor,
                shape = MaterialTheme.shapes.large
            )
            .clip(shape = MaterialTheme.shapes.large)
            .clickable { onProductClicked(product.id) }
    ) {
        Image(
            painter = painterResource(id = product.image),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(MaterialTheme.shapes.large),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.padding(vertical = 4.dp))
        Text(
            modifier = Modifier.padding(horizontal = 8.dp),
            text = product.title,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            modifier = Modifier.padding(horizontal = 8.dp),
            text = product.artist,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            overflow = TextOverflow.Ellipsis,
            maxLines = 2
        )
        Spacer(modifier = Modifier.padding(vertical = 2.dp))
        Row(
            modifier = Modifier
                .padding(horizontal = 8.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                modifier = Modifier.size(12.dp),
                painter = painterResource(R.drawable.ic_star),
                contentDescription = null,
                tint = Color.Unspecified
            )
            Text(
                modifier = Modifier.padding(horizontal = 4.dp),
                text = "4.2 (12 Reviews)",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                overflow = TextOverflow.Ellipsis,
                maxLines = 2
            )

        }
        Row(
            modifier = Modifier
                .padding(bottom = 8.dp, start = 8.dp, end = 8.dp)
                .fillMaxWidth()
                .align(Alignment.End),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = "From £${product.price}",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            MainIconButton(
                modifier = Modifier
                    .size(36.dp),
                onClick = { onLikeClicked(product.id) },
                shape = MaterialTheme.shapes.medium
            ) {
                Icon(
                    modifier = Modifier.size(20.dp),
                    painter = painterResource(
                        id =
                            if (product.isLiked)
                                R.drawable.ic_like_filled
                            else
                                R.drawable.ic_like_outlined
                    ),
                    contentDescription = null,
                    tint =
                        if (product.isLiked)
                            MaterialTheme.colorScheme.errorContainer
                        else
                            MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun ProductItemPreview() {
    ArtiesTheme {
        ProductItem(
            product = dummyProduct
        )
    }
}
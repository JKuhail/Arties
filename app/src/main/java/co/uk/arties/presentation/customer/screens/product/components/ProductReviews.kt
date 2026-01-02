package co.uk.arties.presentation.customer.screens.product.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun ProductReviews(
    modifier: Modifier = Modifier,
    review: Double = 0.0,
    count: Int = 0
) {
    Row(
        modifier = modifier
            .clip(MaterialTheme.shapes.large),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(review.toInt()) {
            Icon(
                modifier = Modifier
                    .size(16.dp)
                    .padding(horizontal = 2.dp),
                painter = painterResource(R.drawable.ic_star),
                contentDescription = null,
                tint = colorResource(R.color.star_color)
            )
        }
        repeat(5 - review.toInt()) {
            Icon(
                modifier = Modifier
                    .size(16.dp)
                    .padding(horizontal = 2.dp),
                painter = painterResource(R.drawable.ic_star_outlined),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface
            )
        }
        Spacer(modifier = Modifier.padding(horizontal = 2.dp))
        Text(
            text = "$review ($count Reviews)",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Icon(
            painter = painterResource(R.drawable.ic_arrow_next),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@PreviewLightDark
@Composable
private fun ProductReviewsPreview() {
    ArtiesTheme {
        ProductReviews(
            review = 4.5,
            count = 100
        )
    }
}
package co.uk.arties.presentation.screens.product.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.presentation.shared.components.PagerIndicator
import co.uk.arties.ui.theme.ArtiesTheme
import co.uk.arties.utils.clickable
import coil3.compose.AsyncImage

@Composable
fun ProductImagesSlider(
    modifier: Modifier = Modifier,
    images: List<String> = emptyList(),
    onImageClicked: (String) -> Unit = {}
) {
    val pagerState = rememberPagerState(initialPage = 0) {
        images.size
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(360.dp)
            .background(
                color = MaterialTheme.colorScheme.surfaceContainer,
                shape = MaterialTheme.shapes.large
            )
            .clip(shape = MaterialTheme.shapes.large)
    ) {
        HorizontalPager(state = pagerState) { index ->
            AsyncImage(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable { onImageClicked(images[index]) },
                model = images[index],
                contentDescription = null,
                contentScale = ContentScale.Crop
            )
        }
        PagerIndicator(
            modifier = Modifier
                .padding(vertical = 8.dp)
                .align(Alignment.BottomCenter),
            pagesCount = images.size,
            selectedPage = pagerState.currentPage
        )

    }
}

@PreviewLightDark
@Composable
private fun ProductImagesSliderPreview() {
    ArtiesTheme {
        ProductImagesSlider(
            images = mutableListOf(
                "https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?q=80&w=400&h=600&auto=format&fit=crop",
                "https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?q=80&w=400&h=600&auto=format&fit=crop",
                "https://images.unsplash.com/photo-1583743814966-8936f5b7be1a?q=80&w=400&h=600&auto=format&fit=crop"
            )
        )
    }
}
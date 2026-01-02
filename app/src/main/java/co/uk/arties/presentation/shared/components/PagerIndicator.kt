package co.uk.arties.presentation.shared.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun PagerIndicator(
    modifier: Modifier = Modifier,
    pagesCount: Int,
    selectedPage: Int,
    selectedColor: Color = MaterialTheme.colorScheme.surfaceContainerHighest,
    unselectedColor: Color = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.3f)
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(pagesCount) { page ->
            Box(
                modifier = Modifier
                    .padding(horizontal = 2.dp)
                    .size(12.dp)
                    .clip(CircleShape)
                    .background(if (page == selectedPage) selectedColor else unselectedColor)
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun PagerIndicatorPreview() {
    ArtiesTheme {
        PagerIndicator(pagesCount = 3, selectedPage = 0)
    }
}
package co.uk.arties.presentation.customer.screens.main.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.uk.arties.core.dummyCategory
import co.uk.arties.domain.models.HomeItem
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun CategoryItem(
    modifier: Modifier = Modifier,
    category: HomeItem,
    onClick: (id: Int) -> Unit = {}
) {
    Row(
        modifier = modifier
            .height(60.dp)
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .clickable { onClick(category.id) }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Image(
            modifier = Modifier.size(50.dp),
            painter = painterResource(id = category.image),
            contentDescription = null,
            contentScale = ContentScale.Crop,
        )
        Spacer(Modifier.padding(horizontal = 8.dp))
        Text(
            text = category.title,
            style = MaterialTheme.typography.bodyLarge.copy(fontSize = 18.sp),
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@PreviewLightDark
@Composable
private fun CategoryItemPreview() {
    ArtiesTheme {
        CategoryItem(
            category = dummyCategory
        )
    }
}
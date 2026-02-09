package co.uk.arties.presentation.customer.screens.product.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.presentation.shared.components.MainIconButton
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun ProductAppBar(
    modifier: Modifier = Modifier,
    onBackClicked: () -> Unit = {},
    onLikeClicked: () -> Unit = {},
    onShareClicked: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        MainIconButton(
            shape = MaterialTheme.shapes.extraLarge,
            modifier = Modifier
                .size(36.dp),
            onClick = { onBackClicked() },
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_back),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        MainIconButton(
            shape = MaterialTheme.shapes.extraLarge,
            modifier = Modifier
                .padding(horizontal = 8.dp)
                .size(36.dp),
            onClick = { onLikeClicked() },
        ) {
            Icon(
                modifier = Modifier.size(20.dp),
                painter = painterResource(id = R.drawable.ic_like_outlined),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface
            )
        }
        MainIconButton(
            shape = MaterialTheme.shapes.extraLarge,
            modifier = Modifier
                .size(36.dp),
            onClick = { onShareClicked() },
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_share),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@PreviewLightDark
@Composable
private fun ProductAppBarPreview() {
    ArtiesTheme {
        ProductAppBar()
    }
}
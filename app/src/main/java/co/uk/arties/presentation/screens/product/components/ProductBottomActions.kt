package co.uk.arties.presentation.screens.product.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.presentation.shared.components.MainButton
import co.uk.arties.presentation.shared.components.SecondaryButton
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun ProductBottomActions(
    modifier: Modifier = Modifier,
    onBuyNowClicked: () -> Unit = {},
    onAddToCartClicked: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.background,
                shape = RoundedCornerShape(
                    topStart = 12.dp,
                    topEnd = 12.dp
                )
            )
            .padding(16.dp)
    ) {
        MainButton(
            modifier = Modifier.weight(1f),
            text = R.string.product_buy_now,
            onClick = onBuyNowClicked
        )
        Spacer(modifier = Modifier.padding(horizontal = 8.dp))
        SecondaryButton(
            modifier = Modifier.weight(1f),
            text = R.string.product_add_to_cart,
            onClick = onAddToCartClicked
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@PreviewLightDark
@Composable
private fun ProductAppBarPreview() {
    ArtiesTheme {
        ProductBottomActions()
    }
}
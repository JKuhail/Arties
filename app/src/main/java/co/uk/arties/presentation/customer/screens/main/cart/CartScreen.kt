package co.uk.arties.presentation.customer.screens.main.cart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.core.dummyCartUiState
import co.uk.arties.presentation.customer.screens.main.cart.components.CartItem
import co.uk.arties.presentation.customer.screens.main.cart.state.CartEvent
import co.uk.arties.presentation.customer.screens.main.cart.state.CartUiState
import co.uk.arties.presentation.shared.components.MainButton
import co.uk.arties.presentation.shared.components.SecondaryAppBar
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun CartScreen(
    modifier: Modifier = Modifier,
    cartUiState: CartUiState? = dummyCartUiState,
    onEvent: (CartEvent) -> Unit = {}
) {

    val totalPrice = rememberSaveable(cartUiState?.cartData) {
        String.format(
            "%.2f",
            cartUiState?.cartData?.sumOf { it.price * it.quantity } ?: 0.0
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        SecondaryAppBar(title = stringResource(R.string.home_nav_cart))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(
                vertical = 16.dp,
                horizontal = 16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                items = cartUiState?.cartData ?: emptyList(),
                key = { it.id }
            ) {
                CartItem(
                    cartItem = it,
                    onEvent = onEvent
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.background,
                    shape = RoundedCornerShape(
                        topStart = 16.dp,
                        topEnd = 16.dp
                    )
                )
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.padding(vertical = 16.dp)) {
                Text(
                    text = stringResource(R.string.cart_screen_total),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "£$totalPrice",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            MainButton(
                text = R.string.cart_screen_checkout,
                icon = R.drawable.ic_cart
            ) {
                onEvent(CartEvent.OnCheckoutClicked)
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun CartScreenPreview() {
    ArtiesTheme {
        CartScreen()
    }
}
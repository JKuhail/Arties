package co.uk.arties.presentation.screens.product

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.core.dummyHomeCategory
import co.uk.arties.core.dummyProductDetails
import co.uk.arties.presentation.screens.product.components.ProductAppBar
import co.uk.arties.presentation.screens.product.components.ProductBottomActions
import co.uk.arties.presentation.screens.product.components.ProductImagesSlider
import co.uk.arties.presentation.screens.product.components.ProductReviews
import co.uk.arties.presentation.screens.product.components.RelatedProducts
import co.uk.arties.presentation.screens.product.components.ProductQuantity
import co.uk.arties.presentation.screens.product.state.ProductEvent
import co.uk.arties.presentation.screens.product.state.ProductUiState
import co.uk.arties.presentation.shared.components.RadioButtonGroup
import co.uk.arties.presentation.shared.components.SecondaryButton
import co.uk.arties.presentation.shared.models.RadioItem
import co.uk.arties.ui.theme.ArtiesTheme
import co.uk.arties.utils.clickable

@Composable
fun ProductScreen(
    modifier: Modifier = Modifier,
    uiState: ProductUiState,
    onEvent: (ProductEvent) -> Unit = {}
) {
    val scrollState = rememberScrollState()
    val headerHeight = 360.dp

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(state = scrollState)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(headerHeight)
                    .graphicsLayer {
                        translationY = scrollState.value * 0.5f
                        alpha = 1f - (scrollState.value / headerHeight.toPx())
                    }
            ) {
                ProductImagesSlider(
                    modifier = Modifier.fillMaxSize(),
                    images = uiState.productData?.image ?: emptyList(),
                    onImageClicked = {
                        onEvent(ProductEvent.OnImageClicked(it.toString()))
                    }
                )
            }

            Column(
                modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
                    .background(
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        shape = MaterialTheme.shapes.large
                    )
            ) {
                Column(
                    modifier = Modifier
                        .clip(
                            RoundedCornerShape(
                                topStart = 12.dp,
                                topEnd = 12.dp,
                            )
                        )
                        .clickable {
                            onEvent(ProductEvent.OnReviewsClicked(uiState.productData?.id ?: 0))
                        }
                        .padding(all = 16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            modifier = Modifier.weight(0.7f),
                            text = "Modern Customised Shirt",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.weight(0.05f))
                        Text(
                            modifier = Modifier.weight(0.25f),
                            text = "£50.00",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.End
                        )
                    }
                    ProductReviews(
                        review = 4.5,
                        count = 100
                    )
                }
                Spacer(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(0.5.dp)
                        .background(MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f))
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color = MaterialTheme.colorScheme.surfaceContainerHighest)
                        .clickable {
                            onEvent(
                                ProductEvent.OnArtistClicked(
                                    uiState.productData?.artistId ?: 0
                                )
                            )
                        }
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.dummy_artist_pic),
                        contentDescription = null,
                        modifier = Modifier
                            .size(45.dp)
                            .clip(RoundedCornerShape(50.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.padding(horizontal = 8.dp))
                    Column {
                        Text(
                            text = "Jad Kuhail",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Row {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_pin),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.padding(horizontal = 2.dp))
                            Text(
                                text = "United Kingdom",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    SecondaryButton(
                        text = R.string.product_follow,
                        onClick = {
                            onEvent(
                                ProductEvent.OnFollowClicked(
                                    uiState.productData?.artistId ?: 0
                                )
                            )
                        }
                    )
                }
                Spacer(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(0.5.dp)
                        .background(MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f))
                )
                Column(modifier = Modifier.padding(all = 16.dp)) {
                    Text(
                        text = "Description",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.padding(vertical = 4.dp))
                    Text(
                        text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                RadioButtonGroup(
                    title = "Colour",
                    items = listOf(
                        RadioItem(
                            id = 1,
                            text = "#1C1C1C" to "Charcoal Black",
                            isSelected = true
                        ),
                        RadioItem(
                            id = 2,
                            text = "#D8CFC4" to "Warm Sand Beige",
                            isSelected = false
                        ),
                        RadioItem(
                            id = 3,
                            text = "#6B7C59" to "Muted Olive Green",
                            isSelected = false
                        )
                    )
                )
                RadioButtonGroup(
                    title = "Size",
                    description = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua",
                    items = listOf(
                        RadioItem(
                            id = 1,
                            text = "S" to "Small",
                            isSelected = true
                        ),
                        RadioItem(
                            id = 2,
                            text = "M" to "Medium",
                            isSelected = false
                        ),
                        RadioItem(
                            id = 3,
                            text = "L" to "Large",
                            isSelected = false
                        )
                    )
                )
                ProductQuantity(
                    quantity = uiState.productData?.quantity ?: 1,
                    onQuantityChanged = {
                        onEvent(ProductEvent.OnQuantityChanged(it))
                    }
                )
                Spacer(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(0.5.dp)
                        .background(MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f))
                )
                RelatedProducts(
                    products = dummyHomeCategory.homeItems
                )
            }
            Spacer(modifier = Modifier.padding(vertical = 40.dp))
        }
        ProductAppBar(
            modifier = Modifier.align(Alignment.TopCenter),
            onBackClicked = { onEvent(ProductEvent.OnBackClicked) },
            onLikeClicked = { onEvent(ProductEvent.OnLikeClicked(uiState.productData?.id ?: 0)) },
            onShareClicked = {
                onEvent(
                    ProductEvent.OnShareClicked(
                        uiState.productData?.shareUrl ?: ""
                    )
                )
            }
        )
        ProductBottomActions(
            modifier = Modifier.align(Alignment.BottomCenter),
            onBuyNowClicked = {
                onEvent(
                    ProductEvent.OnBuyNowClicked(
                        uiState.productData?.id ?: 0
                    )
                )
            },
            onAddToCartClicked = {
                onEvent(
                    ProductEvent.OnAddToCartClicked(
                        uiState.productData?.id ?: 0
                    )
                )
            }
        )
    }
}


@PreviewLightDark
@Composable
private fun ProductScreenPreview() {
    ArtiesTheme {
        ProductScreen(
            uiState = ProductUiState(
                productData = dummyProductDetails
            )
        )
    }
}
package co.uk.arties.presentation.customer.screens.product.state

import co.uk.arties.domain.models.ProductDetails

data class ProductUiState(
    val isLoading: Boolean = false,
    val productData: ProductDetails? = null,
    val exception: Exception? = null
)
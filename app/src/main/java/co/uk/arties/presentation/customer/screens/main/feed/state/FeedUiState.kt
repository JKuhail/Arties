package co.uk.arties.presentation.customer.screens.main.feed.state

import co.uk.arties.domain.models.Feed

data class FeedUiState(
    val isLoading: Boolean = false,
    val feedData: List<Feed>? = null,
    val exception: Exception? = null
)

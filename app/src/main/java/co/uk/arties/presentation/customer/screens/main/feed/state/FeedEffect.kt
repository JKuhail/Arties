package co.uk.arties.presentation.customer.screens.main.feed.state

sealed class FeedEffect {
    class NavigateToProduct(val id: String) : FeedEffect()
    class NavigateToArtist(val id: String) : FeedEffect()
}
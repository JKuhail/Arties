package co.uk.arties.presentation.customer.screens.main.feed.state

sealed class FeedEvent {
    class OnLikeClicked(val id: String) : FeedEvent()
    class OnArtistClicked(val id: String) : FeedEvent()
    class OnItemClicked(val id: String) : FeedEvent()
    object OnRefresh : FeedEvent()
}

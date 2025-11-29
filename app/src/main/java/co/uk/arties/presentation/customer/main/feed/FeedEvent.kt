package co.uk.arties.presentation.customer.main.feed

sealed class FeedEvent {
    class OnUpvoteClicked(val id: String) : FeedEvent()
    class OnDownvoteClicked(val id: String) : FeedEvent()
    class OnArtistClicked(val id: String) : FeedEvent()
    class OnItemClicked(val id: String) : FeedEvent()
    class OnOptionsClicked(val id: String) : FeedEvent()
    object OnRefresh : FeedEvent()
}

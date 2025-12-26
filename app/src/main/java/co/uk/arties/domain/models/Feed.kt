package co.uk.arties.domain.models

data class Feed(
    val id: String,
    val artistId: String,
    val artistProfilePhotoURL: String,
    val artistName: String,
    val content: String,
    val createdAt: String,
    val upvote: Int,
    val downvote: Int,
    val mediaURLs: List<String>,
    var isLiked: Boolean = false
)

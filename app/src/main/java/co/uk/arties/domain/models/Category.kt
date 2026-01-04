package co.uk.arties.domain.models

data class Category(
    val id: Int,
    val title: String,
    val description: String,
    val image: Int,
    val products: List<HomeItem>
)

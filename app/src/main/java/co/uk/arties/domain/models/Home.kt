package co.uk.arties.domain.models

data class Home(
    val notificationsCount: Int = 0,
    val slider: List<Int>, //todo: change this when connecting to backend
    val categories: List<Category>,
    val homeCategories: List<HomeCategory>
)

data class HomeCategory(
    val title: String,
    val id: Int,
    val products: List<Product>
)

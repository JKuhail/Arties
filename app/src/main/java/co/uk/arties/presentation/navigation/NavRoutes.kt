package co.uk.arties.presentation.navigation

sealed class NavRoutes(val route: String) {

    data object Onboard : NavRoutes("onboard")
    data object Login : NavRoutes("login")
    data object Register : NavRoutes("register")
    data object ForgotPassword : NavRoutes("forgot_password")

    data object Main : NavRoutes("customer_main")
    data object Home : NavRoutes("customer_home")
    data object Cart : NavRoutes("customer_cart")
    data object Wishlist : NavRoutes("customer_wishlist")
    data object Feed : NavRoutes("customer_feed")
    data object ProductDetails : NavRoutes("customer_product_details")
    data object Profile : NavRoutes("customer_profile")
    data object Category : NavRoutes("customer_category")
    data object Notifications : NavRoutes("customer_notifications")
    data object Search : NavRoutes("customer_search")
    data object ArtistProfile : NavRoutes("customer_artist_profile")

    data object Checkout : NavRoutes("customer_checkout")
    data object OrderTracking : NavRoutes("customer_order_tracking")
    data object EditProfile : NavRoutes("customer_edit_profile")
    data object Settings : NavRoutes("customer_settings")
    data object Password : NavRoutes("customer_password")
    data object Addresses : NavRoutes("customer_addresses")
    data object Orders : NavRoutes("customer_orders")
    data object Privacy : NavRoutes("customer_privacy")
    data object Terms : NavRoutes("customer_terms")
    data object About : NavRoutes("customer_about")
    data object Delete : NavRoutes("customer_delete")
    data object Logout : NavRoutes("customer_logout")
}
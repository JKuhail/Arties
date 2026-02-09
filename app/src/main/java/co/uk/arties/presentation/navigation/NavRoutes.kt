package co.uk.arties.presentation.navigation

sealed class NavRoutes(val route: String) {

    // Shared
    data object Onboard : NavRoutes("onboard")
    data object Login : NavRoutes("login")
    data object Register : NavRoutes("register")
    data object ForgotPassword : NavRoutes("forgot_password")

    // Artist routes
    sealed class Artist(route: String) : NavRoutes(route) {
        data object Dashboard : Artist("artist_dashboard")
        data object Upload : Artist("artist_upload")
        data object Mockup : Artist("artist_mockup")
        data object Storefront : Artist("artist_storefront")
        data object Orders : Artist("artist_orders")
        data object Wallet : Artist("artist_wallet")
    }

    // Customer routes
    sealed class Customer(route: String) : NavRoutes(route) {
        data object Main : Customer("customer_main")
        data object Home : Customer("customer_home")
        data object Cart : Customer("customer_cart")
        data object Wishlist : Customer("customer_wishlist")
        data object Feed : Customer("customer_feed")
        data object ProductDetails : Customer("customer_product_details")
        data object Profile : Customer("customer_profile")
        data object Category : Customer("customer_category")
        data object Notifications : Customer("customer_notifications")
        data object Search : Customer("customer_search")
        data object ArtistProfile : Customer("customer_artist_profile")

        data object Checkout : Customer("customer_checkout")
        data object OrderTracking : Customer("customer_order_tracking")
        data object EditProfile : Customer("customer_edit_profile")
        data object Settings : Customer("customer_settings")
        data object Password : Customer("customer_password")
        data object Addresses : Customer("customer_addresses")
        data object Orders : Customer("customer_orders")
        data object Privacy : Customer("customer_privacy")
        data object Terms : Customer("customer_terms")
        data object About : Customer("customer_about")
        data object Delete : Customer("customer_delete")
        data object Logout : Customer("customer_logout")
    }
}
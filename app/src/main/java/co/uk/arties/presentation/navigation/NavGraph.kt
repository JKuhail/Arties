package co.uk.arties.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import co.uk.arties.presentation.customer.screens.artist.ArtistProfileScreen
import co.uk.arties.presentation.customer.screens.category.CategoryScreen
import co.uk.arties.presentation.customer.screens.main.cart.CartRoute
import co.uk.arties.presentation.customer.screens.main.feed.FeedRoute
import co.uk.arties.presentation.customer.screens.main.home.HomeRoute
import co.uk.arties.presentation.customer.screens.main.wishlist.WishlistRoute
import co.uk.arties.presentation.customer.screens.notifications.NotificationsScreen
import co.uk.arties.presentation.customer.screens.product.ProductScreen
import co.uk.arties.presentation.customer.screens.profile.ProfileScreen
import co.uk.arties.presentation.customer.screens.search.SearchScreen

@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
    startDestination: String,
    navController: NavHostController,
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination
    ) {

        // Customer Home navigation
        navigation(
            route = NavRoutes.Customer.Main.route,
            startDestination = NavRoutes.Customer.Home.route
        ) {
            composable(NavRoutes.Customer.Home.route) {
                HomeRoute(navController = navController)
            }
            composable(NavRoutes.Customer.Feed.route) {
                FeedRoute(navController = navController)
            }
            composable(NavRoutes.Customer.Cart.route) {
                CartRoute(navController = navController)
            }
            composable(NavRoutes.Customer.Wishlist.route) {
                WishlistRoute(navController = navController)
            }
            composable(NavRoutes.Customer.Profile.route) {
                ProfileScreen()
            }
            composable(NavRoutes.Customer.ProductDetails.route) {
                ProductScreen()
            }
            composable(NavRoutes.Customer.Category.route) {
                CategoryScreen()
            }
            composable(NavRoutes.Customer.Notifications.route) {
                NotificationsScreen()
            }
            composable(NavRoutes.Customer.Search.route) {
                SearchScreen()
            }
            composable(NavRoutes.Customer.ArtistProfile.route) {
                ArtistProfileScreen()
            }
        }
    }
}
package co.uk.arties.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import co.uk.arties.presentation.customer.main.cart.CartScreen
import co.uk.arties.presentation.customer.main.feed.FeedScreen
import co.uk.arties.presentation.customer.main.home.HomeScreen
import co.uk.arties.presentation.customer.main.wishlist.WishlistScreen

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
                HomeScreen()
            }
            composable(NavRoutes.Customer.Feed.route) {
                FeedScreen()
            }
            composable(NavRoutes.Customer.Cart.route) {
                CartScreen()
            }
            composable(NavRoutes.Customer.Wishlist.route) {
                WishlistScreen()
            }

        }
    }
}
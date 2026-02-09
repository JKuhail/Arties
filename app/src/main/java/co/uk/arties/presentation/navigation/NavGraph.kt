package co.uk.arties.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import co.uk.arties.presentation.customer.screens.artist.ArtistProfileScreen
import co.uk.arties.presentation.customer.screens.category.CategoryRoute
import co.uk.arties.presentation.customer.screens.main.cart.CartRoute
import co.uk.arties.presentation.customer.screens.main.feed.FeedRoute
import co.uk.arties.presentation.customer.screens.main.home.HomeRoute
import co.uk.arties.presentation.customer.screens.main.wishlist.WishlistRoute
import co.uk.arties.presentation.customer.screens.notifications.NotificationsRoute
import co.uk.arties.presentation.customer.screens.product.ProductRoute
import co.uk.arties.presentation.customer.screens.profile.ProfileRoute
import co.uk.arties.presentation.customer.screens.registration.forgot_password.ForgotPasswordRoute
import co.uk.arties.presentation.customer.screens.registration.login.LoginRoute
import co.uk.arties.presentation.customer.screens.registration.register.RegisterRoute
import co.uk.arties.presentation.customer.screens.search.SearchRoute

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

        navigation(
            route = NavRoutes.Onboard.route,
            startDestination = NavRoutes.Login.route
        ) {
            composable(NavRoutes.Login.route) {
                LoginRoute(navController)
            }
            composable(NavRoutes.Register.route) {
                RegisterRoute(navController)
            }
            composable(NavRoutes.ForgotPassword.route) {
                ForgotPasswordRoute(navController)
            }
        }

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
                ProfileRoute(navController = navController)
            }
            composable(NavRoutes.Customer.ProductDetails.route) {
                ProductRoute(navController = navController)
            }
            composable(NavRoutes.Customer.Category.route) {
                CategoryRoute(navController = navController)
            }
            composable(NavRoutes.Customer.Notifications.route) {
                NotificationsRoute(navController = navController)
            }
            composable(NavRoutes.Customer.Search.route) {
                SearchRoute(navController = navController)
            }
            composable(NavRoutes.Customer.ArtistProfile.route) {
                ArtistProfileScreen()
            }
/*            composable(NavRoutes.Customer.EditProfile.route) {
                EditProfileScreen()
            }
            composable(NavRoutes.Customer.Settings.route) {
                SettingsScreen()
            }
            composable(NavRoutes.Customer.Password.route) {
                PasswordScreen()
            }
            composable(NavRoutes.Customer.Addresses.route) {
                AddressesScreen()
            }
            composable(NavRoutes.Customer.Orders.route) {
                OrdersScreen()
            }
            composable(NavRoutes.Customer.Privacy.route) {
                PrivacyScreen()
            }
            composable(NavRoutes.Customer.Terms.route) {
                TermsScreen()
            }
            composable(NavRoutes.Customer.About.route) {
                AboutScreen()
            }
            composable(NavRoutes.Customer.Delete.route) {
                DeleteScreen()
            }
            composable(NavRoutes.Customer.Logout.route) {
                LogoutScreen()
            }*/
        }
    }
}
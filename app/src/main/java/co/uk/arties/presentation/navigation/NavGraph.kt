package co.uk.arties.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import co.uk.arties.presentation.screens.artist.ArtistProfileScreen
import co.uk.arties.presentation.screens.category.CategoryRoute
import co.uk.arties.presentation.screens.main.cart.CartRoute
import co.uk.arties.presentation.screens.main.feed.FeedRoute
import co.uk.arties.presentation.screens.main.home.HomeRoute
import co.uk.arties.presentation.screens.main.wishlist.WishlistRoute
import co.uk.arties.presentation.screens.notifications.NotificationsRoute
import co.uk.arties.presentation.screens.product.ProductRoute
import co.uk.arties.presentation.screens.profile.ProfileRoute
import co.uk.arties.presentation.screens.registration.forgot_password.ForgotPasswordRoute
import co.uk.arties.presentation.screens.registration.login.LoginRoute
import co.uk.arties.presentation.screens.registration.register.RegisterRoute
import co.uk.arties.presentation.screens.search.SearchRoute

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
            route = NavRoutes.Main.route,
            startDestination = NavRoutes.Home.route
        ) {
            composable(NavRoutes.Home.route) {
                HomeRoute(navController = navController)
            }
            composable(NavRoutes.Feed.route) {
                FeedRoute(navController = navController)
            }
            composable(NavRoutes.Cart.route) {
                CartRoute(navController = navController)
            }
            composable(NavRoutes.Wishlist.route) {
                WishlistRoute(navController = navController)
            }
            composable(NavRoutes.Profile.route) {
                ProfileRoute(navController = navController)
            }
            composable(NavRoutes.ProductDetails.route) {
                ProductRoute(navController = navController)
            }
            composable(NavRoutes.Category.route) {
                CategoryRoute(navController = navController)
            }
            composable(NavRoutes.Notifications.route) {
                NotificationsRoute(navController = navController)
            }
            composable(NavRoutes.Search.route) {
                SearchRoute(navController = navController)
            }
            composable(NavRoutes.ArtistProfile.route) {
                ArtistProfileScreen()
            }
/*            composable(NavRoutes.EditProfile.route) {
                EditProfileScreen()
            }
            composable(NavRoutes.Settings.route) {
                SettingsScreen()
            }
            composable(NavRoutes.Password.route) {
                PasswordScreen()
            }
            composable(NavRoutes.Addresses.route) {
                AddressesScreen()
            }
            composable(NavRoutes.Orders.route) {
                OrdersScreen()
            }
            composable(NavRoutes.Privacy.route) {
                PrivacyScreen()
            }
            composable(NavRoutes.Terms.route) {
                TermsScreen()
            }
            composable(NavRoutes.About.route) {
                AboutScreen()
            }
            composable(NavRoutes.Delete.route) {
                DeleteScreen()
            }
            composable(NavRoutes.Logout.route) {
                LogoutScreen()
            }*/
        }
    }
}
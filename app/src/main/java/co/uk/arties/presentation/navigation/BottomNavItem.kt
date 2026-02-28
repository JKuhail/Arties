package co.uk.arties.presentation.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import co.uk.arties.R

sealed class BottomNavItem(
    val navRoute: NavRoutes,
    @param:StringRes val label: Int,
    @param:DrawableRes val icon: Int,
    @param:DrawableRes val iconFilled: Int,
) {
    data object Home : BottomNavItem(
        NavRoutes.Home,
        R.string.home_nav_home,
        R.drawable.ic_nav_home,
        R.drawable.ic_nav_home_filled
    )

    object Feed : BottomNavItem(
        NavRoutes.Feed,
        R.string.home_nav_feed,
        R.drawable.ic_nav_feed,
        R.drawable.ic_nav_feed_filled
    )

    object Cart : BottomNavItem(
        NavRoutes.Cart,
        R.string.home_nav_cart,
        R.drawable.ic_nav_cart,
        R.drawable.ic_nav_cart_filled
    )

    object Wishlist :
        BottomNavItem(
            NavRoutes.Wishlist,
            R.string.home_nav_wishlist,
            R.drawable.ic_nav_wishlist,
            R.drawable.ic_nav_wishlist_filled
        )


}

package co.uk.arties.presentation.shared.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import co.uk.arties.presentation.navigation.BottomNavItem
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun BottomBar(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    items: List<BottomNavItem> = listOf(
        BottomNavItem.Home,
        BottomNavItem.Feed,
        BottomNavItem.Cart,
        BottomNavItem.Wishlist
    )
) {
    NavigationBar(
        modifier = modifier
            .clip(
                MaterialTheme.shapes.large.copy(
                    bottomEnd = CornerSize(0.dp),
                    bottomStart = CornerSize(0.dp)
                )
            ),
        tonalElevation = 0.dp
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            items.forEach { item ->
                NavigationBarItem(
                    selected = currentRoute == item.navRoute.route,
                    onClick = {
                        if (navController.currentDestination?.route != item.navRoute.route) {
                            navController.navigate(item.navRoute.route) {
                                popUpTo(navController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    icon = {
                        Icon(
                            modifier = Modifier.size(24.dp),
                            painter = painterResource(
                                id =
                                    if (item.navRoute.route == navController.currentDestination?.route)
                                        item.iconFilled
                                    else
                                        item.icon
                            ),
                            contentDescription = stringResource(item.label)
                        )
                    },
                    label = {
                        Text(
                            text = stringResource(item.label),
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight =
                                    if (item.navRoute.route == navController.currentDestination?.route)
                                        FontWeight.SemiBold
                                    else
                                        FontWeight.Medium
                            )
                        )
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun BottomBarPreview() {
    ArtiesTheme {
        BottomBar(
            navController = rememberNavController()
        )
    }
}
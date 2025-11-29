package co.uk.arties.core

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import co.uk.arties.presentation.customer.main.home.HomeScreen
import co.uk.arties.presentation.navigation.NavGraph
import co.uk.arties.presentation.navigation.NavRoutes
import co.uk.arties.presentation.shared.components.BottomBar
import co.uk.arties.ui.theme.ArtiesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val navController: NavHostController = rememberNavController()
            ArtiesTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        BottomBar(
                            navController = navController
                        )
                    }
                ) { innerPadding ->
                    NavGraph(
                        modifier = Modifier.padding(innerPadding),
                        startDestination = NavRoutes.Customer.Main.route,
                        navController = navController
                    )
                    HomeScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

    @PreviewLightDark
    @Composable
    fun GreetingPreview() {
        ArtiesTheme {
            HomeScreen()
        }
    }
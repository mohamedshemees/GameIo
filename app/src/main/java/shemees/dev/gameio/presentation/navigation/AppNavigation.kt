package shemees.dev.gameio.presentation.navigation

import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import shemees.dev.gameio.presentation.feature.game_details.GameDetailsScreen
import shemees.dev.gameio.presentation.feature.home.HomeScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController,
        startDestination = "home", modifier = Modifier.navigationBarsPadding()) {
        composable("home") {
            HomeScreen(onGameClick = { gameId ->
                navController.navigate("details/$gameId")
            })
        }
        composable(
            route = "details/{gameId}",
            arguments = listOf(navArgument("gameId") { type = NavType.IntType })
        ) {
            GameDetailsScreen(onBackClicked = { navController.popBackStack() })
        }
    }
}

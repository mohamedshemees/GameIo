package shemees.dev.gameio.presentation.navigation

/*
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
*/

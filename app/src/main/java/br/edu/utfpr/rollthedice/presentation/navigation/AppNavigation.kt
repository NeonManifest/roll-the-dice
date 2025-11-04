package br.edu.utfpr.rollthedice.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.edu.utfpr.rollthedice.presentation.screens.DicePoolScreen
import br.edu.utfpr.rollthedice.presentation.screens.RollResultsScreen

sealed class Screen(val route: String) {
    object DicePool : Screen("dice_pool")
    object RollResults : Screen("roll_results")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.DicePool.route
    ) {
        composable(Screen.DicePool.route) {
            DicePoolScreen(
                onNavigateToResults = {
                    navController.navigate(Screen.RollResults.route)
                }
            )
        }
        composable(Screen.RollResults.route) {
            RollResultsScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
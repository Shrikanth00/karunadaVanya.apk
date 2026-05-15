package com.example.karunadavanya

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen()
        }
        composable(Screen.Wiki.route) {
            WildlifeWikiScreen()
        }
        composable(Screen.Alerts.route) {
            AlertsScreen(
                onAlertClick = { alertId ->
                    navController.navigate(Screen.AlertDetail.createRoute(alertId))
                }
            )
        }
        composable(Screen.Safety.route) {
            SafetyGuideScreen()
        }
        composable(Screen.Sounds.route) {
            ForestSoundsScreen()
        }
        composable(
            route = Screen.AlertDetail.route,
            arguments = listOf(navArgument("alertId") { type = NavType.StringType })
        ) { backStackEntry ->
            val alertId = backStackEntry.arguments?.getString("alertId") ?: ""
            AlertDetailScreen(
                alertId = alertId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

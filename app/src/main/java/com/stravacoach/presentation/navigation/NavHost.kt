package com.stravacoach.presentation.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.stravacoach.presentation.ui.coach.CoachScreen
import com.stravacoach.presentation.ui.detail.DetailScreen
import com.stravacoach.presentation.ui.history.HistoryScreen
import com.stravacoach.presentation.ui.home.HomeScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object History : Screen("history")
    object Coach : Screen("coach")
    object Detail : Screen("detail/{runId}") {
        fun createRoute(runId: Long) = "detail/$runId"
    }
}

@Composable
fun StravaNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: String = Screen.Home.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToDetail = { runId ->
                    navController.navigate(Screen.Detail.createRoute(runId))
                }
            )
        }
        
        composable(Screen.History.route) {
            HistoryScreen(
                onNavigateToDetail = { runId ->
                    navController.navigate(Screen.Detail.createRoute(runId))
                }
            )
        }
        
        composable(Screen.Coach.route) {
            CoachScreen()
        }
        
        composable(
            route = Screen.Detail.route,
            arguments = listOf(
                navArgument("runId") { type = NavType.LongType }
            )
        ) {
            DetailScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

package com.mindmatrix.shilpakala.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mindmatrix.shilpakala.ui.screens.DetailScreen
import com.mindmatrix.shilpakala.ui.screens.GalleryScreen
import com.mindmatrix.shilpakala.ui.screens.TimelineScreen
import com.mindmatrix.shilpakala.ui.screens.HeritageScreen

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = "gallery") {
        composable("gallery") {
            GalleryScreen(
                onTimelineClick = { navController.navigate("timeline") },
                onHeritageClick = { navController.navigate("heritage") },
                onSculptureClick = { id -> navController.navigate("detail/$id") }
            )
        }
        composable("timeline") {
            TimelineScreen(onBackClick = { navController.popBackStack() })
        }
        composable("heritage") {
            HeritageScreen(onBackClick = { navController.popBackStack() })
        }
        composable(
            route = "detail/{sculptureId}",
            arguments = listOf(navArgument("sculptureId") { type = NavType.StringType })
        ) { backStackEntry ->
            val sculptureId = backStackEntry.arguments?.getString("sculptureId") ?: ""
            DetailScreen(
                sculptureId = sculptureId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

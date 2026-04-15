package com.example.recruitmenttest.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.recruitmenttest.ui.detail.TourDetailScreen
import com.example.recruitmenttest.ui.home.HomeScreen
import kotlinx.serialization.Serializable

/**
 * Definition of navigation using Serializable Routes for safety
 */
@Serializable object HomeRoute
@Serializable data class TourDetailRoute(val tourID: Long)
@Composable
fun AppNavigation() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = HomeRoute) {

        composable<HomeRoute> {
            HomeScreen(
                onNavigateToTourDetail = { tourID ->
                    nav.navigate(TourDetailRoute(tourID))
                }
            )
        }

        composable<TourDetailRoute> { backStack ->
            val route = backStack.toRoute<TourDetailRoute>()
            TourDetailScreen(
                tourID = route.tourID,
                onNavigateBack = { nav.popBackStack() }
            )
        }

    }
}
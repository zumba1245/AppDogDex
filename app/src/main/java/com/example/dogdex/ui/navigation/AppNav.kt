package com.example.dogdex.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.dogdex.ui.screens.dogdex.DogDexScreen
import com.example.dogdex.ui.screens.detail.DogDetailScreen
import com.example.dogdex.ui.screens.favorites.FavoritesScreen

@Composable
fun AppNav() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "dogdex"
    ) {
        composable(
            route = "dogdex",
            exitTransition = {
                slideOutHorizontally(targetOffsetX = { -1000 }, animationSpec = tween(400)) + fadeOut(animationSpec = tween(400))
            },
            popEnterTransition = {
                slideInHorizontally(initialOffsetX = { -1000 }, animationSpec = tween(400)) + fadeIn(animationSpec = tween(400))
            }
        ) {
            DogDexScreen(
                onDogClick = { id ->
                    navController.navigate("detail/$id")
                },
                onFavoritesClick = {
                    navController.navigate("favorites")
                }
            )
        }
        
        composable(
            route = "favorites",
            enterTransition = {
                slideInHorizontally(initialOffsetX = { 1000 }, animationSpec = tween(400)) + fadeIn(animationSpec = tween(400))
            },
            exitTransition = {
                slideOutHorizontally(targetOffsetX = { 1000 }, animationSpec = tween(400)) + fadeOut(animationSpec = tween(400))
            }
        ) {
            FavoritesScreen(
                onDogClick = { id -> navController.navigate("detail/$id") },
                onBack = { navController.navigateUp() }
            )
        }

        composable(
            route = "detail/{dogId}",
            arguments = listOf(
                navArgument("dogId") {
                    type = NavType.IntType
                }
            ),
            enterTransition = {
                slideInHorizontally(initialOffsetX = { 1000 }, animationSpec = tween(400)) + fadeIn(animationSpec = tween(400))
            },
            exitTransition = {
                slideOutHorizontally(targetOffsetX = { 1000 }, animationSpec = tween(400)) + fadeOut(animationSpec = tween(400))
            }
        ) { backStackEntry ->
            val dogId = backStackEntry.arguments?.getInt("dogId") ?: 0
            DogDetailScreen(
                dogId = dogId,
                onBack = { navController.navigateUp() }
            )
        }
    }
}

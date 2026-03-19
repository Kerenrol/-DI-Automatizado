package com.alilopez.kt_demohilt.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.alilopez.kt_demohilt.features.jsonplaceholder.presentation.screens.PostsScreen
import com.alilopez.kt_demohilt.features.rickandmorty.presentation.screens.CharactersScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = AppScreens.CharactersScreen.route
    ) {
        composable(AppScreens.CharactersScreen.route) {
            CharactersScreen(navController = navController)
        }
        composable(AppScreens.PostsScreen.route) {
            PostsScreen(navController = navController)
        }
    }
}
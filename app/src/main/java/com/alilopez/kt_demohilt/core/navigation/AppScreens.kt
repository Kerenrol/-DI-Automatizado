package com.alilopez.kt_demohilt.core.navigation

sealed class AppScreens(val route: String) {
    object CharactersScreen : AppScreens("characters_screen")
    object PostsScreen : AppScreens("posts_screen")
}
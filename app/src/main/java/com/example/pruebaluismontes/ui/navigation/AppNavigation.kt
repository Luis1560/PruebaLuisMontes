package com.example.pruebaluismontes.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pruebaluismontes.ui.auth.LoginScreen
import com.example.pruebaluismontes.ui.auth.RegisterScreen
import com.example.pruebaluismontes.ui.characters.CharactersScreen
import com.example.pruebaluismontes.ui.detail.DetailScreen
import com.example.pruebaluismontes.ui.favorites.FavoritesScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login",
        modifier = modifier
    ) {
        composable("login") {
            LoginScreen(
                onLoggedIn = {
                    navController.navigate("characters") {
                        popUpTo("login") {inclusive = true}
                    }
                },
                onNavigateToRegister = { navController.navigate("register")}
            )
        }
        composable("register") {
            RegisterScreen(
                onRegistered = {
                    navController.navigate("characters") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.popBackStack()}
            )
        }
        composable("characters") {
            CharactersScreen(
                onCharacterClick = { id -> navController.navigate("detail/${id}") },
                onFavoritesClick = {  navController.navigate("favorites")}
            )
        }
        composable("favorites") {
            FavoritesScreen(
                onCharacterClick = { id -> navController.navigate("detail/$id") }
            )
        }

        composable(
            route = "detail/{characterId}",
            arguments = listOf(
                navArgument("characterId") { type = NavType.IntType }
            )
        ) {
            DetailScreen()
        }
    }
}
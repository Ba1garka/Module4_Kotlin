package com.example.module6_2.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.module6_2.presentation.ui.screen.favorite.FavoritesScreen
import com.example.module6_2.presentation.ui.screen.list.PhotoListScreen
import com.example.module6_2.presentation.ui.screen.login.LoginScreen
import com.example.module6_2.presentation.viewmodel.PhotoDetailViewModel
import com.example.module6_2.presentation.viewmodel.PhotoListViewModel
import com.example.module6_2.presentation.ui.screen.detail.PhotoDetailScreen


@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("favorites") {
            FavoritesScreen(navController = navController)
        }

        composable("login") {
            LoginScreen(
                navController = navController
            )
        }

        composable("photo_list") {
            val viewModel: PhotoListViewModel = viewModel()
            PhotoListScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable(
            route = "photo_detail/{photoId}",
            arguments = listOf(
                navArgument("photoId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val photoId = backStackEntry.arguments?.getString("photoId") ?: return@composable
            val viewModel: PhotoDetailViewModel = viewModel()
            PhotoDetailScreen(
                navController = navController,
                photoId = photoId,
                viewModel = viewModel
            )
        }
    }
}


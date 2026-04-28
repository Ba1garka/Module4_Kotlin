package com.example.module6_1.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.module6_1.presentation.ui.screen.detail.PhotoDetailScreen
import com.example.module6_1.presentation.ui.screen.list.PhotoListScreen
import com.example.module6_1.presentation.viewmodel.PhotoDetailViewModel
import com.example.module6_1.presentation.viewmodel.PhotoListViewModel

@Composable
fun Navigation() {
    val navController = rememberNavController()

    val viewModel: PhotoListViewModel = viewModel()
    val viewModelDetail: PhotoDetailViewModel = viewModel()
    NavHost(
        navController = navController,
        startDestination = "photo_list"
    ) {
        composable("photo_list") {
            PhotoListScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable(
            route = "photo_detail/{photoId}",
            arguments = listOf(navArgument("photoId") { type = NavType.StringType })
        ) { backStackEntry ->
            val photoId = backStackEntry.arguments?.getString("photoId") ?: return@composable

            PhotoDetailScreen(
                navController = navController,
                photoId = photoId,
                viewModel = viewModelDetail
            )
        }
    }
}
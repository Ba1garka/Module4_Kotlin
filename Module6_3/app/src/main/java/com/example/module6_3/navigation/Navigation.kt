package com.example.module6_3.navigation

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.module6_3.presentation.ui.screen.detail.UserDetailScreen
import com.example.module6_3.presentation.ui.screen.list.UserListScreen
import com.example.module6_3.presentation.ui.screen.login.LoginScreen
import com.example.module6_3.presentation.viewmodel.LoginViewModel
import com.example.module6_3.presentation.viewmodel.UserDetailViewModel
import com.example.module6_3.presentation.viewmodel.UserListViewModel

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            val loginViewModel: LoginViewModel = viewModel()
            LoginScreen(
                navController = navController,
                viewModel = loginViewModel
            )
        }

        composable("user_list") {
            val userListViewModel: UserListViewModel = viewModel()
            UserListScreen(
                navController = navController,
                viewModel = userListViewModel
            )
        }

        composable(
            route = "user_detail/{userId}",
            arguments = listOf(
                navArgument("userId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getInt("userId") ?: return@composable
            val userDetailViewModel: UserDetailViewModel = viewModel()
            UserDetailScreen(
                navController = navController,
                userId = userId,
                viewModel = userDetailViewModel
            )
        }
    }
}
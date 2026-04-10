package com.example.module33.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.module33.presentation.ui.screen.TodoDetailScreen
import com.example.module33.presentation.ui.screen.TodoFormScreen
import com.example.module33.presentation.ui.screen.TodoListScreen

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "todo_list"
    ) {

        composable("todo_list") {
            TodoListScreen(
                navController = navController
            )
        }


        composable(
            "todo_detail/{todoId}",
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val todoId = backStackEntry.arguments?.getInt("todoId") ?: 0
            TodoDetailScreen(
                navController = navController,
                todoId = todoId
            )
        }

        composable("todo_add") {
            TodoFormScreen(
                navController = navController,
                todoId = null
            )
        }

        composable(
            "todo_edit/{todoId}",
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val todoId = backStackEntry.arguments?.getInt("todoId") ?: 0
            TodoFormScreen(
                navController = navController,
                todoId = todoId
            )
        }
    }
}
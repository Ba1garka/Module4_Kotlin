package com.example.module51

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.module51.ui.screen.NoteEditorScreen
import com.example.module51.ui.screen.NoteScreen
import com.example.module51.ui.screen.NoteViewModel
import com.example.module51.ui.screen.photo.CameraScreen
import com.example.module51.ui.screen.photo.GalleryScreen
import com.example.module51.ui.screen.photo.PhotoViewModel
import com.example.module51.ui.theme.Module51Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val photoViewModel = PhotoViewModel()

        setContent {
            Module51Theme {
//                Surface(
//                    modifier = Modifier.fillMaxSize(),
//                    color = MaterialTheme.colorScheme.background
//                ) {
//                    val navController = rememberNavController()
//                    val noteViewModel = NoteViewModel()
//                    NavHost(
//                        navController = navController,
//                        startDestination = "note_list"
//                    ) {
//                        composable("note_list") {
//                            NoteScreen(
//                                navController = navController,
//                                viewModel = noteViewModel
//                            )
//                        }
//                        composable(
//                            route = "note_editor/{noteFileName}",
//                            arguments = listOf(
//                                navArgument("noteFileName") {
//                                    defaultValue = ""
//                                    type = NavType.StringType
//                                }
//                            )
//                        ) { backStackEntry ->
//                            val noteFileName = backStackEntry.arguments?.getString("noteFileName") ?: ""
//                            println("DEBUG noteFileName: '$noteFileName'")
//                            NoteEditorScreen(
//                                navController = navController,
//                                noteFileName = noteFileName,
//                                viewModel = noteViewModel
//                            )
//                        }
//                    }
//                }
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()


                    NavHost(
                        navController = navController,
                        startDestination = "gallery"
                    ) {
                        composable("gallery") {
                            GalleryScreen(
                                navController = navController,
                                viewModel = photoViewModel
                            )
                        }
                        composable("camera") {
                            CameraScreen(
                                navController = navController,
                                viewModel = photoViewModel
                            )
                        }
                    }
                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Module51Theme {

    }
}
package com.dfbp.rickandmortylist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
/*
Entrada de la app organiza Jetpack y maneja las pantalleas de la app
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp() {
    val navController = rememberNavController()
    val viewModel: CharacterViewModel = viewModel()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            CharacterListScreen(navController, viewModel)
        }
        composable("form/{characterId}") { backStackEntry ->
            val characterId = backStackEntry.arguments?.getString("characterId")?.toIntOrNull()
            CharacterFormScreen(navController, viewModel, characterId)
        }
    }
}

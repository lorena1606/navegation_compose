package com.example.navegation_compose.ui.navHost

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import  androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.navegation_compose.ui.screen.HomeScreen
import com.example.navegation_compose.ui.screen.ProfileScreen
import com.example.navegation_compose.ui.viewModel.MainViewModel

@Composable
fun Navegation() {
    val navController = rememberNavController()
    val mainViewModel: MainViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(navController)
        }
        composable("profile/{id}") { backstack ->
            val id = backstack.arguments?.getString("id")
            ProfileScreen(navController, id, mainViewModel)
        }
    }
}

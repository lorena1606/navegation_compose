package com.example.navegation_compose.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController

@Composable
fun HomeScreen(navController: NavHostController){
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column() { }
        Text(
            modifier = Modifier.padding(innerPadding),
            text = "Hola desde el home"
        )
        Button(
            onClick = {
                navController.navigate("profile/25")
            }
        ) {
            Text(
                text = "Ir a profile"
            )
        }
    }
}
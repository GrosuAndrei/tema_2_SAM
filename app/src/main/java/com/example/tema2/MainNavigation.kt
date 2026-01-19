package com.example.tema2

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.tema2.Screens.*
@Composable
fun MainNavigation(navController: NavHostController, padding: PaddingValues, onShowMessage: (String) -> Unit) {

    Scaffold(
        bottomBar = { BottomBar(navController) }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "linear",
            modifier = Modifier.padding(padding)
        ) {
            composable("constraint") {
                ConstraintScreen(paddingValues, onButtonClick = onShowMessage)
            }
            composable("grid") {
                GridScreen(paddingValues, onButtonClick = onShowMessage)
            }
            composable("table") {
                TableScreen(paddingValues, onButtonClick = onShowMessage)
            }
            composable("linear") {
                LinearScreen(paddingValues, onButtonClick = onShowMessage)
            }
        }
    }
}
package com.example.tema2

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun BottomBar(navController: NavHostController) {

    val screens = listOf(
        BottomNavItem.Linear,
        BottomNavItem.Grid,
        BottomNavItem.Constraint,
        BottomNavItem.Table
    )

    NavigationBar {
        val navBackStackEntry = navController.currentBackStackEntryAsState()

        screens.forEach { screen ->
            val selected = navBackStackEntry.value?.destination?.hierarchy?.any {
                it.route == screen.route
            } == true

            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(screen.route) {
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { Icon(screen.icon, contentDescription = screen.label) },
                label = {
                    Text(screen.label, fontSize = 16.sp)
                }
            )
        }
    }
}
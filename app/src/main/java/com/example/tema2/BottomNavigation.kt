package com.example.tema2

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*

sealed class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    val label: String
) {
    object Linear : BottomNavItem("linear", Icons.Filled.Home, "Linear")
    object Grid : BottomNavItem("grid", Icons.Filled.Email, "Grid")
    object Constraint : BottomNavItem("table", Icons.Filled.Menu, "Table")
    object Table : BottomNavItem("constraint", Icons.Filled.Notifications, "Constaint")
}
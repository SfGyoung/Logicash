package com.example.logicash.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : Screen(
        route = "home",
        title = "首页",
        icon = Icons.Filled.Home
    )

    object Analysis : Screen(
        route = "analysis",
        title = "分析",
        icon = Icons.Filled.DateRange
    )

    object Profile : Screen(
        route = "profile",
        title = "我的",
        icon = Icons.Filled.Person
    )
}

val bottomNavItems = listOf(
    Screen.Home,
    Screen.Analysis,
    Screen.Profile
)
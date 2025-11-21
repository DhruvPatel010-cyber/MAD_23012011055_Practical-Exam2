package com.example.mad_23012011055_practical_exam2.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
}

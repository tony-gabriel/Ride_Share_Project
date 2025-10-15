package com.deaelum.android.lincride.Presentation.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object EndTripScreen : Screen("endTripScreen")
}
package com.deliverytracker.app.ui

sealed class Screen(val route: String) {
    data object Dashboard : Screen("dashboard")
    data object List : Screen("list")
    data object Add : Screen("add")
}

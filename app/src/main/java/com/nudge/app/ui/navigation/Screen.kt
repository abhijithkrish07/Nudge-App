package com.nudge.app.ui.navigation

sealed class Screen(val route: String) {
    object Home     : Screen("home")
    object Add      : Screen("add/{reminderId}") {
        fun createRoute(reminderId: Long = -1L) = "add/$reminderId"
    }
    object Habits   : Screen("habits")
    object Pomodoro : Screen("pomodoro")
    object Stats    : Screen("stats")
    object Challenge : Screen("challenge/{reminderId}") {
        fun createRoute(reminderId: Long) = "challenge/$reminderId"
    }
}

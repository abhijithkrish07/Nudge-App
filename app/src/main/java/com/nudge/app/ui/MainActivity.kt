package com.nudge.app.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.nudge.app.ui.add.AddReminderScreen
import com.nudge.app.ui.habits.HabitsScreen
import com.nudge.app.ui.home.HomeScreen
import com.nudge.app.ui.navigation.Screen
import com.nudge.app.ui.pomodoro.PomodoroScreen
import com.nudge.app.ui.stats.StatsScreen
import com.nudge.app.ui.theme.NudgeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NudgeTheme {
                NudgeApp()
            }
        }
    }
}

@Composable
fun NudgeApp() {
    val navController = rememberNavController()

    val bottomNavItems = listOf(
        Triple(Screen.Home,     Icons.Default.NotificationsActive, "Home"),
        Triple(Screen.Habits,   Icons.Default.EmojiEvents,         "Habits"),
        Triple(Screen.Pomodoro, Icons.Default.Timer,               "Pomodoro"),
        Triple(Screen.Stats,    Icons.Default.BarChart,            "Stats")
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                bottomNavItems.forEach { (screen, icon, label) ->
                    NavigationBarItem(
                        selected = currentDestination?.hierarchy?.any {
                            it.route == screen.route
                        } == true,
                        onClick  = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState    = true
                            }
                        },
                        icon  = { Icon(icon, label) },
                        label = { Text(label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController    = navController,
            startDestination = Screen.Home.route,
            modifier         = Modifier.padding(padding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onAddReminder  = { navController.navigate(Screen.Add.createRoute()) },
                    onEditReminder = { id -> navController.navigate(Screen.Add.createRoute(id)) }
                )
            }
            composable(
                route     = Screen.Add.route,
                arguments = listOf(navArgument("reminderId") {
                    type = NavType.LongType; defaultValue = -1L
                })
            ) { backStackEntry ->
                AddReminderScreen(
                    reminderId = backStackEntry.arguments?.getLong("reminderId") ?: -1L,
                    onSaved    = { navController.popBackStack() },
                    onBack     = { navController.popBackStack() }
                )
            }
            composable(Screen.Habits.route)   { HabitsScreen() }
            composable(Screen.Pomodoro.route) { PomodoroScreen() }
            composable(Screen.Stats.route)    { StatsScreen() }
        }
    }
}

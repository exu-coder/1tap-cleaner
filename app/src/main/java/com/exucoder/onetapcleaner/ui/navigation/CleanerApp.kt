package com.exucoder.onetapcleaner.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.exucoder.onetapcleaner.ui.screens.OnboardingScreen
import com.exucoder.onetapcleaner.ui.screens.PlaceholderScreen

private data class Tab(
    val route: String,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

private val tabs = listOf(
    Tab("clean", "Clean", Icons.Filled.CleaningServices),
    Tab("files", "Files", Icons.Filled.Folder),
    Tab("apps", "Apps", Icons.Filled.Smartphone),
    Tab("stats", "Stats", Icons.Filled.BarChart),
    Tab("settings", "Settings", Icons.Filled.Settings)
)

@Composable
fun CleanerApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = currentRoute in tabs.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    tabs.forEach { tab ->
                        val selected = backStackEntry?.destination?.hierarchy
                            ?.any { it.route == tab.route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(tab.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(tab.icon, contentDescription = tab.label) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "onboarding",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("onboarding") {
                OnboardingScreen(
                    onContinue = {
                        navController.navigate("clean") {
                            popUpTo("onboarding") { inclusive = true }
                        }
                    }
                )
            }
            tabs.forEach { tab ->
                composable(tab.route) {
                    PlaceholderScreen(
                        title = tab.label,
                        description = when (tab.route) {
                            "clean" -> "Your private cleaning dashboard will appear here."
                            "files" -> "Review files safely before removing anything."
                            "apps" -> "Installed apps and storage details will appear here."
                            "stats" -> "Local storage and cleaning history will appear here."
                            else -> "Privacy, permissions and app preferences."
                        }
                    )
                }
            }
        }
    }
}

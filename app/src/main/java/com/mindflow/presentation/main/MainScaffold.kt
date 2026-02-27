package com.mindflow.presentation.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.SelfImprovement
import androidx.compose.material.icons.rounded.Support
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mindflow.navigation.Routes
import com.mindflow.presentation.breathing.BreathingScreen
import com.mindflow.presentation.home.HomeScreen
import com.mindflow.presentation.insights.InsightsScreen
import com.mindflow.presentation.journal.JournalScreen
import com.mindflow.presentation.mood.MoodScreen
import com.mindflow.presentation.profile.ProfileScreen

private data class TabItem(
    val route: String,
    val label: String,
    val icon: @Composable () -> Unit,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScaffold(
    onOpenCrisis: () -> Unit,
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val tabs = listOf(
        TabItem(Routes.Tabs.Home, "Home") { Icon(Icons.Rounded.Home, contentDescription = null) },
        TabItem(Routes.Tabs.Mood, "Mood") { Icon(Icons.Rounded.Favorite, contentDescription = null) },
        TabItem(Routes.Tabs.Journal, "Journal") { Icon(Icons.Rounded.MenuBook, contentDescription = null) },
        TabItem(Routes.Tabs.Breathe, "Breathe") { Icon(Icons.Rounded.SelfImprovement, contentDescription = null) },
        TabItem(Routes.Tabs.Profile, "Profile") { Icon(Icons.Rounded.Person, contentDescription = null) },
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MindFlow") },
                actions = {
                    IconButton(onClick = onOpenCrisis) {
                        Icon(Icons.Rounded.Support, contentDescription = "Crisis help")
                    }
                },
            )
        },
        bottomBar = {
            NavigationBar {
                tabs.forEach { tab ->
                    val selected = when (tab.route) {
                        Routes.Tabs.Mood -> currentRoute == Routes.Tabs.Mood || currentRoute == Routes.Tabs.MoodInsights
                        else -> currentRoute == tab.route
                    }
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
                        icon = tab.icon,
                        label = { Text(tab.label) },
                    )
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { padding ->
        NavHost(
            modifier = Modifier.padding(padding),
            navController = navController,
            startDestination = Routes.Tabs.Home,
        ) {
            composable(Routes.Tabs.Home) {
                HomeScreen(
                    onLogMood = { navController.navigate(Routes.Tabs.Mood) },
                    onOpenJournal = { navController.navigate(Routes.Tabs.Journal) },
                    onOpenBreathe = { navController.navigate(Routes.Tabs.Breathe) },
                )
            }
            composable(Routes.Tabs.Mood) {
                MoodScreen(onOpenInsights = { navController.navigate(Routes.Tabs.MoodInsights) })
            }
            composable(Routes.Tabs.MoodInsights) { InsightsScreen() }
            composable(Routes.Tabs.Journal) { JournalScreen() }
            composable(Routes.Tabs.Breathe) { BreathingScreen() }
            composable(Routes.Tabs.Profile) { ProfileScreen() }
        }
    }
}



package com.example.academicwrite.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.ViewModelProvider
import com.example.academicwrite.ui.screens.HomeScreen
import com.example.academicwrite.ui.screens.LearnScreen
import com.example.academicwrite.ui.screens.PracticeScreen
import com.example.academicwrite.ui.screens.ProgressScreen
import com.example.academicwrite.ui.screens.SettingsScreen
import com.example.academicwrite.ui.screens.VocabularyScreen
import com.example.academicwrite.viewmodel.ActivityViewModel
import com.example.academicwrite.viewmodel.CourseViewModel
import com.example.academicwrite.viewmodel.DictionaryViewModel
import com.example.academicwrite.viewmodel.SettingsViewModel
import com.example.academicwrite.viewmodel.ViewModelFactory

private object AppRoutes {
    const val HOME = "home"
    const val LEARN = "learn"
    const val PRACTICE = "practice"
    const val PROGRESS = "progress"
    const val SETTINGS = "settings"
    const val VOCABULARY = "vocabulary"
}

private data class NavigationItem(
    val route: String,
    val title: String,
    val symbol: String
)

private val navigationItems = listOf(
    NavigationItem(AppRoutes.HOME, "Home", "⌂"),
    NavigationItem(AppRoutes.LEARN, "Learn", "▤"),
    NavigationItem(AppRoutes.PRACTICE, "Practice", "✓"),
    NavigationItem(AppRoutes.PROGRESS, "Progress", "▥"),
    NavigationItem(AppRoutes.VOCABULARY, "Vocabulary", "A"),
    NavigationItem(AppRoutes.SETTINGS, "Settings", "⚙")
)

@Composable
fun AcademicWriteNavigation(viewModelFactory: ViewModelFactory) {

    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            val currentBackStackEntry =
                navController.currentBackStackEntryAsState()

            val currentRoute =
                currentBackStackEntry.value?.destination?.route

            NavigationBar {
                navigationItems.forEach { item ->

                    NavigationBarItem(
                        selected = currentRoute == item.route,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(
                                    navController.graph.findStartDestination().id
                                ) {
                                    saveState = true
                                }

                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Text(text = item.symbol)
                        },
                        label = {
                            Text(text = item.title)
                        }
                    )
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = AppRoutes.HOME,
            modifier = Modifier.padding(innerPadding)
        ) {

            composable(AppRoutes.HOME) {
                HomeScreen(
                    onStartLearning = {
                        navController.navigate(AppRoutes.LEARN)
                    },
                    onOpenPractice = {
                        navController.navigate(AppRoutes.PRACTICE)
                    },
                    onOpenLearn = {
                        navController.navigate(AppRoutes.LEARN)
                    }
                )
            }

            composable(AppRoutes.LEARN) { backStackEntry ->

                val courseViewModel = ViewModelProvider(
                    backStackEntry,
                    viewModelFactory
                )[CourseViewModel::class.java]

                LearnScreen(
                    viewModel = courseViewModel
                )
            }

            composable(AppRoutes.PRACTICE) { backStackEntry ->

                val activityViewModel = ViewModelProvider(
                    backStackEntry,
                    viewModelFactory
                )[ActivityViewModel::class.java]

                PracticeScreen(
                    activityViewModel = activityViewModel
                )
            }

            composable(AppRoutes.PROGRESS) { backStackEntry ->

                val courseViewModel = ViewModelProvider(
                    backStackEntry,
                    viewModelFactory
                )[CourseViewModel::class.java]

                val activityViewModel = ViewModelProvider(
                    backStackEntry,
                    viewModelFactory
                )[ActivityViewModel::class.java]

                ProgressScreen(
                    courseViewModel = courseViewModel,
                    activityViewModel = activityViewModel
                )
            }

            composable(AppRoutes.SETTINGS) { backStackEntry ->

                val settingsViewModel = ViewModelProvider(
                    backStackEntry,
                    viewModelFactory
                )[SettingsViewModel::class.java]

                SettingsScreen(
                    viewModel = settingsViewModel
                )
            }

            composable(AppRoutes.VOCABULARY) { backStackEntry ->

                val dictionaryViewModel = ViewModelProvider(
                    backStackEntry,
                    viewModelFactory
                )[DictionaryViewModel::class.java]

                VocabularyScreen(
                    viewModel = dictionaryViewModel
                )
            }
        }
    }
}

@Composable
private fun PlaceholderScreen(
    title: String,
    description: String
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = title)
        Text(text = description)
    }
}
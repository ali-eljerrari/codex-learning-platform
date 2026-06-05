package com.codex.learning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.codex.learning.ui.navigation.Screen
import com.codex.learning.ui.screens.OnboardingScreen
import com.codex.learning.ui.screens.PlaygroundScreen
import com.codex.learning.ui.screens.TrackDetailScreen
import com.codex.learning.ui.theme.CodexTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CodexTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = androidx.compose.material3.MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Onboarding.route
                    ) {
                        composable(Screen.Onboarding.route) {
                            OnboardingScreen(
                                onStartLearning = { trackId ->
                                    navController.navigate(Screen.TrackDetail.createRoute(trackId))
                                }
                            )
                        }
                        composable(
                            route = Screen.TrackDetail.route,
                            arguments = listOf(navArgument("trackId") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val trackId = backStackEntry.arguments?.getString("trackId") ?: "python"
                            TrackDetailScreen(
                                trackId = trackId,
                                onBack = {
                                    navController.popBackStack()
                                },
                                onSelectLesson = { lessonId ->
                                    navController.navigate(Screen.Playground.createRoute(trackId, lessonId))
                                }
                            )
                        }
                        composable(
                            route = Screen.Playground.route,
                            arguments = listOf(
                                navArgument("trackId") { type = NavType.StringType },
                                navArgument("lessonId") { type = NavType.StringType }
                            )
                        ) { backStackEntry ->
                            val trackId = backStackEntry.arguments?.getString("trackId") ?: "python"
                            val lessonId = backStackEntry.arguments?.getString("lessonId") ?: "1"
                            PlaygroundScreen(
                                trackId = trackId,
                                lessonId = lessonId,
                                onBack = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

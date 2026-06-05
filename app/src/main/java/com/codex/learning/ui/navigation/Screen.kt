package com.codex.learning.ui.navigation

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object TrackDetail : Screen("track_detail/{trackId}") {
        fun createRoute(trackId: String) = "track_detail/$trackId"
    }
    object Playground : Screen("playground/{trackId}/{lessonId}") {
        fun createRoute(trackId: String, lessonId: String) = "playground/$trackId/$lessonId"
    }
}

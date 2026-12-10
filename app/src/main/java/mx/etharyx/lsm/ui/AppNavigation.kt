package mx.etharyx.lsm.ui

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import mx.etharyx.lsm.ui.home.HomeScreen
import mx.etharyx.lsm.ui.lesson.LessonScreen
import mx.etharyx.lsm.ui.progress.ProgressScreen
import mx.etharyx.lsm.ui.welcome.WelcomeScreen

private enum class AppRoute {
    WELCOME,
    HOME,
    LESSON,
    PROGRESS,
}

@Composable
fun EtharyxApp() {
    var route by remember { mutableStateOf(AppRoute.WELCOME) }
    var accessMode by remember { mutableStateOf(AccessMode.GUEST) }
    var lessonCompleted by remember { mutableStateOf(false) }

    BackHandler(enabled = route == AppRoute.LESSON || route == AppRoute.PROGRESS) {
        route = AppRoute.HOME
    }

    when (route) {
        AppRoute.WELCOME -> {
            WelcomeScreen(
                onContinueWithGoogle = {
                    accessMode = AccessMode.GOOGLE_DEMO
                    route = AppRoute.HOME
                },
                onExploreAsGuest = {
                    accessMode = AccessMode.GUEST
                    route = AppRoute.HOME
                },
            )
        }

        AppRoute.HOME -> {
            HomeScreen(
                accessMode = accessMode,
                lessonCompleted = lessonCompleted,
                onOpenLesson = { route = AppRoute.LESSON },
                onOpenProgress = { route = AppRoute.PROGRESS },
            )
        }

        AppRoute.LESSON -> {
            LessonScreen(
                onBackToHome = { route = AppRoute.HOME },
                onMarkCompleted = {
                    lessonCompleted = true
                    route = AppRoute.PROGRESS
                },
            )
        }

        AppRoute.PROGRESS -> {
            ProgressScreen(
                accessMode = accessMode,
                lessonCompleted = lessonCompleted,
                onOpenLesson = { route = AppRoute.LESSON },
                onOpenHome = { route = AppRoute.HOME },
                onSimulateGoogleAccess = { accessMode = AccessMode.GOOGLE_DEMO },
            )
        }
    }
}
